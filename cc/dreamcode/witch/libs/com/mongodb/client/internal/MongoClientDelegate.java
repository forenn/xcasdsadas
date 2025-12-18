/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.ClientSessionOptions;
import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.MongoInternalException;
import cc.dreamcode.witch.libs.com.mongodb.MongoQueryException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.MongoTimeoutException;
import cc.dreamcode.witch.libs.com.mongodb.ReadConcern;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.TransactionOptions;
import cc.dreamcode.witch.libs.com.mongodb.WriteConcern;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.ClientSession;
import cc.dreamcode.witch.libs.com.mongodb.client.SynchronousContextProvider;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.ClientSessionBinding;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.ClientSessionImpl;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.Crypt;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.CryptBinding;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.OperationExecutor;
import cc.dreamcode.witch.libs.com.mongodb.internal.IgnorableRequestContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ClusterAwareReadWriteBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ClusterBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReadBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReadWriteBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.WriteBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Cluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.ReadOperation;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.WriteOperation;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.ServerSessionPool;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.util.concurrent.atomic.AtomicBoolean;

final class MongoClientDelegate {
    private final Cluster cluster;
    private final ServerSessionPool serverSessionPool;
    private final Object originator;
    private final OperationExecutor operationExecutor;
    private final Crypt crypt;
    @Nullable
    private final ServerApi serverApi;
    private final CodecRegistry codecRegistry;
    @Nullable
    private final SynchronousContextProvider contextProvider;
    private final AtomicBoolean closed;

    MongoClientDelegate(Cluster cluster, CodecRegistry codecRegistry, Object originator, @Nullable OperationExecutor operationExecutor, @Nullable Crypt crypt, @Nullable ServerApi serverApi, @Nullable SynchronousContextProvider contextProvider) {
        this.cluster = cluster;
        this.codecRegistry = codecRegistry;
        this.contextProvider = contextProvider;
        this.serverSessionPool = new ServerSessionPool(cluster, serverApi);
        this.originator = originator;
        this.operationExecutor = operationExecutor == null ? new DelegateOperationExecutor() : operationExecutor;
        this.crypt = crypt;
        this.serverApi = serverApi;
        this.closed = new AtomicBoolean();
    }

    public OperationExecutor getOperationExecutor() {
        return this.operationExecutor;
    }

    public ClientSession createClientSession(ClientSessionOptions options, ReadConcern readConcern, WriteConcern writeConcern, ReadPreference readPreference) {
        Assertions.notNull("readConcern", readConcern);
        Assertions.notNull("writeConcern", writeConcern);
        Assertions.notNull("readPreference", readPreference);
        ClientSessionOptions mergedOptions = ClientSessionOptions.builder(options).defaultTransactionOptions(TransactionOptions.merge(options.getDefaultTransactionOptions(), TransactionOptions.builder().readConcern(readConcern).writeConcern(writeConcern).readPreference(readPreference).build())).build();
        return new ClientSessionImpl(this.serverSessionPool, this.originator, mergedOptions, this);
    }

    public void close() {
        if (!this.closed.getAndSet(true)) {
            if (this.crypt != null) {
                this.crypt.close();
            }
            this.serverSessionPool.close();
            this.cluster.close();
        }
    }

    public Cluster getCluster() {
        return this.cluster;
    }

    public CodecRegistry getCodecRegistry() {
        return this.codecRegistry;
    }

    public ServerSessionPool getServerSessionPool() {
        return this.serverSessionPool;
    }

    private class DelegateOperationExecutor
    implements OperationExecutor {
        private DelegateOperationExecutor() {
        }

        @Override
        public <T> T execute(ReadOperation<T> operation, ReadPreference readPreference, ReadConcern readConcern) {
            return this.execute(operation, readPreference, readConcern, null);
        }

        @Override
        public <T> T execute(WriteOperation<T> operation, ReadConcern readConcern) {
            return this.execute(operation, readConcern, null);
        }

        @Override
        public <T> T execute(ReadOperation<T> operation, ReadPreference readPreference, ReadConcern readConcern, @Nullable ClientSession session) {
            if (session != null) {
                session.notifyOperationInitiated(operation);
            }
            ClientSession actualClientSession = this.getClientSession(session);
            ReadBinding binding = this.getReadBinding(readPreference, readConcern, actualClientSession, session == null);
            try {
                if (actualClientSession.hasActiveTransaction() && !binding.getReadPreference().equals(ReadPreference.primary())) {
                    throw new MongoClientException("Read preference in a transaction must be primary");
                }
                T t = operation.execute(binding);
                return t;
            } catch (MongoException e) {
                this.labelException(actualClientSession, e);
                this.clearTransactionContextOnTransientTransactionError(session, e);
                throw e;
            } finally {
                binding.release();
            }
        }

        @Override
        public <T> T execute(WriteOperation<T> operation, ReadConcern readConcern, @Nullable ClientSession session) {
            if (session != null) {
                session.notifyOperationInitiated(operation);
            }
            ClientSession actualClientSession = this.getClientSession(session);
            WriteBinding binding = this.getWriteBinding(readConcern, actualClientSession, session == null);
            try {
                T t = operation.execute(binding);
                return t;
            } catch (MongoException e) {
                this.labelException(actualClientSession, e);
                this.clearTransactionContextOnTransientTransactionError(session, e);
                throw e;
            } finally {
                binding.release();
            }
        }

        WriteBinding getWriteBinding(ReadConcern readConcern, ClientSession session, boolean ownsSession) {
            return this.getReadWriteBinding(ReadPreference.primary(), readConcern, session, ownsSession);
        }

        ReadBinding getReadBinding(ReadPreference readPreference, ReadConcern readConcern, ClientSession session, boolean ownsSession) {
            return this.getReadWriteBinding(readPreference, readConcern, session, ownsSession);
        }

        ReadWriteBinding getReadWriteBinding(ReadPreference readPreference, ReadConcern readConcern, ClientSession session, boolean ownsSession) {
            ClusterAwareReadWriteBinding readWriteBinding = new ClusterBinding(MongoClientDelegate.this.cluster, this.getReadPreferenceForBinding(readPreference, session), readConcern, MongoClientDelegate.this.serverApi, this.getContext());
            if (MongoClientDelegate.this.crypt != null) {
                readWriteBinding = new CryptBinding(readWriteBinding, MongoClientDelegate.this.crypt);
            }
            return new ClientSessionBinding(session, ownsSession, readWriteBinding);
        }

        private RequestContext getContext() {
            RequestContext context = null;
            if (MongoClientDelegate.this.contextProvider != null) {
                context = MongoClientDelegate.this.contextProvider.getContext();
            }
            return context == null ? IgnorableRequestContext.INSTANCE : context;
        }

        private void labelException(ClientSession session, MongoException e) {
            if (session.hasActiveTransaction() && (e instanceof MongoSocketException || e instanceof MongoTimeoutException || e instanceof MongoQueryException && e.getCode() == 91) && !e.hasErrorLabel("UnknownTransactionCommitResult")) {
                e.addLabel("TransientTransactionError");
            }
        }

        private void clearTransactionContextOnTransientTransactionError(@Nullable ClientSession session, MongoException e) {
            if (session != null && e.hasErrorLabel("TransientTransactionError")) {
                session.clearTransactionContext();
            }
        }

        private ReadPreference getReadPreferenceForBinding(ReadPreference readPreference, @Nullable ClientSession session) {
            if (session == null) {
                return readPreference;
            }
            if (session.hasActiveTransaction()) {
                ReadPreference readPreferenceForBinding = session.getTransactionOptions().getReadPreference();
                if (readPreferenceForBinding == null) {
                    throw new MongoInternalException("Invariant violated.  Transaction options read preference can not be null");
                }
                return readPreferenceForBinding;
            }
            return readPreference;
        }

        ClientSession getClientSession(@Nullable ClientSession clientSessionFromOperation) {
            ClientSession session;
            if (clientSessionFromOperation != null) {
                Assertions.isTrue("ClientSession from same MongoClient", clientSessionFromOperation.getOriginator() == MongoClientDelegate.this.originator);
                session = clientSessionFromOperation;
            } else {
                session = MongoClientDelegate.this.createClientSession(ClientSessionOptions.builder().causallyConsistent(false).build(), ReadConcern.DEFAULT, WriteConcern.ACKNOWLEDGED, ReadPreference.primary());
            }
            return session;
        }
    }
}

