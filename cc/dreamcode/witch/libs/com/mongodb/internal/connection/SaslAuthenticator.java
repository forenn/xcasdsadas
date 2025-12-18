/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.AuthenticationMechanism;
import cc.dreamcode.witch.libs.com.mongodb.MongoCredential;
import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.MongoInterruptedException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSecurityException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.SubjectProvider;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.Locks;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.ErrorHandlingResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Authenticator;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MongoCredentialWithCache;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SpeculativeAuthenticator;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Logger;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Loggers;
import cc.dreamcode.witch.libs.com.mongodb.lang.NonNull;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.BsonBinaryWriter;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonString;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.io.BasicOutputBuffer;
import java.security.PrivilegedAction;
import javax.security.auth.Subject;
import javax.security.auth.login.LoginException;
import javax.security.sasl.SaslClient;
import javax.security.sasl.SaslException;

abstract class SaslAuthenticator
extends Authenticator
implements SpeculativeAuthenticator {
    public static final Logger LOGGER = Loggers.getLogger("authenticator");
    private static final String SUBJECT_PROVIDER_CACHE_KEY = "SUBJECT_PROVIDER";

    SaslAuthenticator(MongoCredentialWithCache credential, ClusterConnectionMode clusterConnectionMode, @Nullable ServerApi serverApi) {
        super(credential, clusterConnectionMode, serverApi);
    }

    @Override
    public void authenticate(InternalConnection connection, ConnectionDescription connectionDescription) {
        this.doAsSubject(() -> {
            SaslClient saslClient = this.createSaslClient(connection.getDescription().getServerAddress());
            this.throwIfSaslClientIsNull(saslClient);
            try {
                BsonDocument responseDocument = this.getNextSaslResponse(saslClient, connection);
                BsonInt32 conversationId = responseDocument.getInt32("conversationId");
                while (!responseDocument.getBoolean("done").getValue()) {
                    byte[] response = saslClient.evaluateChallenge(responseDocument.getBinary("payload").getData());
                    if (response == null) {
                        throw new MongoSecurityException(this.getMongoCredential(), "SASL protocol error: no client response to challenge for credential " + this.getMongoCredential());
                    }
                    responseDocument = this.sendSaslContinue(conversationId, response, connection);
                }
                if (!saslClient.isComplete()) {
                    saslClient.evaluateChallenge(responseDocument.getBinary("payload").getData());
                    if (!saslClient.isComplete()) {
                        throw new MongoSecurityException(this.getMongoCredential(), "SASL protocol error: server completed challenges before client completed responses " + this.getMongoCredential());
                    }
                }
            } catch (Exception e) {
                throw this.wrapException(e);
            } finally {
                this.disposeOfSaslClient(saslClient);
            }
            return null;
        });
    }

    @Override
    void authenticateAsync(InternalConnection connection, ConnectionDescription connectionDescription, SingleResultCallback<Void> callback) {
        try {
            this.doAsSubject(() -> {
                SaslClient saslClient = this.createSaslClient(connection.getDescription().getServerAddress());
                this.throwIfSaslClientIsNull(saslClient);
                this.getNextSaslResponseAsync(saslClient, connection, callback);
                return null;
            });
        } catch (Throwable t) {
            callback.onResult(null, t);
        }
    }

    public abstract String getMechanismName();

    protected abstract SaslClient createSaslClient(ServerAddress var1);

    protected void appendSaslStartOptions(BsonDocument saslStartCommand) {
    }

    private void throwIfSaslClientIsNull(@Nullable SaslClient saslClient) {
        if (saslClient == null) {
            throw new MongoSecurityException(this.getMongoCredential(), String.format("This JDK does not support the %s SASL mechanism", this.getMechanismName()));
        }
    }

    private BsonDocument getNextSaslResponse(SaslClient saslClient, InternalConnection connection) {
        BsonDocument response;
        BsonDocument bsonDocument = response = connection.opened() ? null : this.getSpeculativeAuthenticateResponse();
        if (response != null) {
            return response;
        }
        try {
            byte[] serverResponse = saslClient.hasInitialResponse() ? saslClient.evaluateChallenge(new byte[0]) : null;
            return this.sendSaslStart(serverResponse, connection);
        } catch (Exception e) {
            throw this.wrapException(e);
        }
    }

    private void getNextSaslResponseAsync(SaslClient saslClient, InternalConnection connection, SingleResultCallback<Void> callback) {
        SingleResultCallback<Void> errHandlingCallback = ErrorHandlingResultCallback.errorHandlingCallback(callback, LOGGER);
        try {
            BsonDocument response;
            BsonDocument bsonDocument = response = connection.opened() ? null : this.getSpeculativeAuthenticateResponse();
            if (response == null) {
                byte[] serverResponse = saslClient.hasInitialResponse() ? saslClient.evaluateChallenge(new byte[0]) : null;
                this.sendSaslStartAsync(serverResponse, connection, (result, t) -> {
                    if (t != null) {
                        errHandlingCallback.onResult(null, this.wrapException(t));
                        return;
                    }
                    Assertions.assertNotNull(result);
                    if (result.getBoolean("done").getValue()) {
                        this.verifySaslClientComplete(saslClient, (BsonDocument)result, errHandlingCallback);
                    } else {
                        new Continuator(saslClient, (BsonDocument)result, connection, errHandlingCallback).start();
                    }
                });
            } else if (response.getBoolean("done").getValue()) {
                this.verifySaslClientComplete(saslClient, response, errHandlingCallback);
            } else {
                new Continuator(saslClient, response, connection, errHandlingCallback).start();
            }
        } catch (Exception e) {
            callback.onResult(null, this.wrapException(e));
        }
    }

    private void verifySaslClientComplete(SaslClient saslClient, BsonDocument result, SingleResultCallback<Void> callback) {
        if (saslClient.isComplete()) {
            callback.onResult(null, null);
        } else {
            try {
                saslClient.evaluateChallenge(result.getBinary("payload").getData());
                if (saslClient.isComplete()) {
                    callback.onResult(null, null);
                } else {
                    callback.onResult(null, new MongoSecurityException(this.getMongoCredential(), "SASL protocol error: server completed challenges before client completed responses " + this.getMongoCredential()));
                }
            } catch (SaslException e) {
                callback.onResult(null, this.wrapException(e));
            }
        }
    }

    @Nullable
    protected Subject getSubject() {
        Subject subject = this.getMongoCredential().getMechanismProperty("JAVA_SUBJECT", null);
        if (subject != null) {
            return subject;
        }
        try {
            return this.getSubjectProvider().getSubject();
        } catch (LoginException e) {
            throw new MongoSecurityException(this.getMongoCredential(), "Failed to login Subject", (Throwable)e);
        }
    }

    @NonNull
    private SubjectProvider getSubjectProvider() {
        return Locks.withInterruptibleLock(this.getMongoCredentialWithCache().getLock(), () -> {
            SubjectProvider subjectProvider = this.getMongoCredentialWithCache().getFromCache(SUBJECT_PROVIDER_CACHE_KEY, SubjectProvider.class);
            if (subjectProvider == null) {
                subjectProvider = this.getMongoCredential().getMechanismProperty("JAVA_SUBJECT_PROVIDER", null);
                if (subjectProvider == null) {
                    subjectProvider = this.getDefaultSubjectProvider();
                }
                this.getMongoCredentialWithCache().putInCache(SUBJECT_PROVIDER_CACHE_KEY, subjectProvider);
            }
            return subjectProvider;
        });
    }

    @NonNull
    protected SubjectProvider getDefaultSubjectProvider() {
        return () -> null;
    }

    private BsonDocument sendSaslStart(@Nullable byte[] outToken, InternalConnection connection) {
        BsonDocument startDocument = this.createSaslStartCommandDocument(outToken);
        this.appendSaslStartOptions(startDocument);
        return CommandHelper.executeCommand(this.getMongoCredential().getSource(), startDocument, this.getClusterConnectionMode(), this.getServerApi(), connection);
    }

    private BsonDocument sendSaslContinue(BsonInt32 conversationId, byte[] outToken, InternalConnection connection) {
        return CommandHelper.executeCommand(this.getMongoCredential().getSource(), this.createSaslContinueDocument(conversationId, outToken), this.getClusterConnectionMode(), this.getServerApi(), connection);
    }

    private void sendSaslStartAsync(@Nullable byte[] outToken, InternalConnection connection, SingleResultCallback<BsonDocument> callback) {
        BsonDocument startDocument = this.createSaslStartCommandDocument(outToken);
        this.appendSaslStartOptions(startDocument);
        CommandHelper.executeCommandAsync(this.getMongoCredential().getSource(), startDocument, this.getClusterConnectionMode(), this.getServerApi(), connection, callback);
    }

    private void sendSaslContinueAsync(BsonInt32 conversationId, byte[] outToken, InternalConnection connection, SingleResultCallback<BsonDocument> callback) {
        CommandHelper.executeCommandAsync(this.getMongoCredential().getSource(), this.createSaslContinueDocument(conversationId, outToken), this.getClusterConnectionMode(), this.getServerApi(), connection, callback);
    }

    protected BsonDocument createSaslStartCommandDocument(@Nullable byte[] outToken) {
        return new BsonDocument("saslStart", new BsonInt32(1)).append("mechanism", new BsonString(this.getMechanismName())).append("payload", new BsonBinary(outToken != null ? outToken : new byte[]{}));
    }

    private BsonDocument createSaslContinueDocument(BsonInt32 conversationId, byte[] outToken) {
        return new BsonDocument("saslContinue", new BsonInt32(1)).append("conversationId", conversationId).append("payload", new BsonBinary(outToken));
    }

    private void disposeOfSaslClient(SaslClient saslClient) {
        try {
            saslClient.dispose();
        } catch (SaslException saslException) {
            // empty catch block
        }
    }

    protected MongoException wrapException(Throwable t) {
        if (t instanceof MongoInterruptedException) {
            return (MongoInterruptedException)t;
        }
        if (t instanceof MongoSecurityException) {
            return (MongoSecurityException)t;
        }
        return new MongoSecurityException(this.getMongoCredential(), "Exception authenticating " + this.getMongoCredential(), t);
    }

    void doAsSubject(PrivilegedAction<Void> action) {
        Subject subject = this.getSubject();
        if (subject == null) {
            action.run();
        } else {
            Subject.doAs(subject, action);
        }
    }

    static byte[] toBson(BsonDocument document) {
        BasicOutputBuffer buffer = new BasicOutputBuffer();
        new BsonDocumentCodec().encode((BsonWriter)new BsonBinaryWriter(buffer), document, EncoderContext.builder().build());
        byte[] bytes = new byte[buffer.size()];
        System.arraycopy(buffer.getInternalBuffer(), 0, bytes, 0, buffer.getSize());
        return bytes;
    }

    private final class Continuator
    implements SingleResultCallback<BsonDocument> {
        private final SaslClient saslClient;
        private final BsonDocument saslStartDocument;
        private final InternalConnection connection;
        private final SingleResultCallback<Void> callback;

        Continuator(SaslClient saslClient, BsonDocument saslStartDocument, InternalConnection connection, SingleResultCallback<Void> callback) {
            this.saslClient = saslClient;
            this.saslStartDocument = saslStartDocument;
            this.connection = connection;
            this.callback = callback;
        }

        @Override
        public void onResult(@Nullable BsonDocument result, @Nullable Throwable t) {
            if (t != null) {
                this.callback.onResult(null, SaslAuthenticator.this.wrapException(t));
                SaslAuthenticator.this.disposeOfSaslClient(this.saslClient);
                return;
            }
            Assertions.assertNotNull(result);
            if (result.getBoolean("done").getValue()) {
                SaslAuthenticator.this.verifySaslClientComplete(this.saslClient, result, this.callback);
                SaslAuthenticator.this.disposeOfSaslClient(this.saslClient);
            } else {
                this.continueConversation(result);
            }
        }

        public void start() {
            this.continueConversation(this.saslStartDocument);
        }

        private void continueConversation(BsonDocument result) {
            try {
                SaslAuthenticator.this.doAsSubject(() -> {
                    try {
                        SaslAuthenticator.this.sendSaslContinueAsync(this.saslStartDocument.getInt32("conversationId"), this.saslClient.evaluateChallenge(result.getBinary("payload").getData()), this.connection, this);
                    } catch (SaslException e) {
                        throw SaslAuthenticator.this.wrapException(e);
                    }
                    return null;
                });
            } catch (Throwable t) {
                this.callback.onResult(null, t);
                SaslAuthenticator.this.disposeOfSaslClient(this.saslClient);
            }
        }
    }

    protected static abstract class SaslClientImpl
    implements SaslClient {
        private final MongoCredential credential;

        protected SaslClientImpl(MongoCredential credential) {
            this.credential = credential;
        }

        @Override
        public boolean hasInitialResponse() {
            return true;
        }

        @Override
        public byte[] unwrap(byte[] bytes, int i, int i1) {
            throw new UnsupportedOperationException("Not implemented.");
        }

        @Override
        public byte[] wrap(byte[] bytes, int i, int i1) {
            throw new UnsupportedOperationException("Not implemented.");
        }

        @Override
        public Object getNegotiatedProperty(String s) {
            throw new UnsupportedOperationException("Not implemented.");
        }

        @Override
        public void dispose() {
        }

        @Override
        public final String getMechanismName() {
            AuthenticationMechanism authMechanism = this.getCredential().getAuthenticationMechanism();
            if (authMechanism == null) {
                throw new IllegalArgumentException("Authentication mechanism cannot be null");
            }
            return authMechanism.getMechanismName();
        }

        protected final MongoCredential getCredential() {
            return this.credential;
        }
    }
}

