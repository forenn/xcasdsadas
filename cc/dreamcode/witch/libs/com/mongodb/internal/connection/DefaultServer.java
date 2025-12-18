/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.MongoServerUnavailableException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandListener;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerClosedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerListener;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerOpeningEvent;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.ErrorHandlingResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AsyncConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterClock;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterClockAdvancingSessionContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandProtocol;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Connection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ConnectionFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ConnectionPool;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MongoWriteConcernWithResponseException;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ProtocolExecutor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SdamServerDescriptionManager;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerDescriptionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerMonitor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SplittablePayload;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Logger;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Loggers;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.SessionContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import java.util.concurrent.atomic.AtomicInteger;

class DefaultServer
implements ClusterableServer {
    private static final Logger LOGGER = Loggers.getLogger("connection");
    private final ServerId serverId;
    private final ConnectionPool connectionPool;
    private final ClusterConnectionMode clusterConnectionMode;
    private final ConnectionFactory connectionFactory;
    private final ServerMonitor serverMonitor;
    private final SdamServerDescriptionManager sdam;
    private final ServerListener serverListener;
    private final CommandListener commandListener;
    private final ClusterClock clusterClock;
    @Nullable
    private final AtomicInteger operationCount;
    private volatile boolean isClosed;

    DefaultServer(ServerId serverId, ClusterConnectionMode clusterConnectionMode, ConnectionPool connectionPool, ConnectionFactory connectionFactory, ServerMonitor serverMonitor, SdamServerDescriptionManager sdam, ServerListener serverListener, CommandListener commandListener, ClusterClock clusterClock, boolean trackOperationCount) {
        this.sdam = Assertions.assertNotNull(sdam);
        this.serverListener = Assertions.notNull("serverListener", serverListener);
        this.commandListener = commandListener;
        this.clusterClock = Assertions.notNull("clusterClock", clusterClock);
        Assertions.notNull("serverAddress", serverId);
        this.clusterConnectionMode = Assertions.notNull("clusterConnectionMode", clusterConnectionMode);
        this.connectionFactory = Assertions.notNull("connectionFactory", connectionFactory);
        this.connectionPool = Assertions.notNull("connectionPool", connectionPool);
        this.serverId = serverId;
        serverListener.serverOpening(new ServerOpeningEvent(this.serverId));
        this.serverMonitor = serverMonitor;
        this.operationCount = trackOperationCount ? new AtomicInteger() : null;
    }

    @Override
    public Connection getConnection(OperationContext operationContext) {
        if (this.isClosed) {
            throw new MongoServerUnavailableException(String.format("The server at %s is no longer available", this.serverId.getAddress()));
        }
        SdamServerDescriptionManager.SdamIssue.Context exceptionContext = this.sdam.context();
        this.operationBegin();
        try {
            return OperationCountTrackingConnection.decorate(this, this.connectionFactory.create(this.connectionPool.get(operationContext), new DefaultServerProtocolExecutor(), this.clusterConnectionMode));
        } catch (Throwable e) {
            try {
                this.operationEnd();
                if (e instanceof MongoException) {
                    this.sdam.handleExceptionBeforeHandshake(SdamServerDescriptionManager.SdamIssue.specific(e, exceptionContext));
                }
            } catch (Exception suppressed) {
                e.addSuppressed(suppressed);
            }
            throw e;
        }
    }

    @Override
    public void getConnectionAsync(OperationContext operationContext, SingleResultCallback<AsyncConnection> callback) {
        if (this.isClosed) {
            callback.onResult(null, new MongoServerUnavailableException(String.format("The server at %s is no longer available", this.serverId.getAddress())));
            return;
        }
        SdamServerDescriptionManager.SdamIssue.Context exceptionContext = this.sdam.context();
        this.operationBegin();
        this.connectionPool.getAsync(operationContext, (result, t) -> {
            if (t != null) {
                try {
                    this.operationEnd();
                    this.sdam.handleExceptionBeforeHandshake(SdamServerDescriptionManager.SdamIssue.specific(t, exceptionContext));
                } catch (Exception suppressed) {
                    t.addSuppressed(suppressed);
                } finally {
                    callback.onResult(null, t);
                }
            } else {
                callback.onResult(AsyncOperationCountTrackingConnection.decorate(this, this.connectionFactory.createAsync(Assertions.assertNotNull(result), new DefaultServerProtocolExecutor(), this.clusterConnectionMode)), null);
            }
        });
    }

    @Override
    public int operationCount() {
        return this.operationCount == null ? -1 : this.operationCount.get();
    }

    private void operationBegin() {
        if (this.operationCount != null) {
            this.operationCount.incrementAndGet();
        }
    }

    private void operationEnd() {
        if (this.operationCount != null) {
            Assertions.assertTrue(this.operationCount.decrementAndGet() >= 0);
        }
    }

    @Override
    public void resetToConnecting() {
        this.sdam.update(ServerDescriptionHelper.unknownConnectingServerDescription(this.serverId, null));
    }

    @Override
    public void invalidate() {
        if (!this.isClosed()) {
            this.sdam.handleExceptionAfterHandshake(SdamServerDescriptionManager.SdamIssue.unspecified(this.sdam.context()));
        }
    }

    @Override
    public void close() {
        if (!this.isClosed()) {
            this.connectionPool.close();
            this.serverMonitor.close();
            this.isClosed = true;
            this.serverListener.serverClosed(new ServerClosedEvent(this.serverId));
        }
    }

    @Override
    public boolean isClosed() {
        return this.isClosed;
    }

    @Override
    public void connect() {
        this.serverMonitor.connect();
    }

    ConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    SdamServerDescriptionManager sdamServerDescriptionManager() {
        return this.sdam;
    }

    ServerId serverId() {
        return this.serverId;
    }

    private class DefaultServerProtocolExecutor
    implements ProtocolExecutor {
        private DefaultServerProtocolExecutor() {
        }

        @Override
        public <T> T execute(CommandProtocol<T> protocol, InternalConnection connection, SessionContext sessionContext) {
            try {
                protocol.sessionContext(new ClusterClockAdvancingSessionContext(sessionContext, DefaultServer.this.clusterClock));
                return protocol.execute(connection);
            } catch (MongoException e) {
                try {
                    DefaultServer.this.sdam.handleExceptionAfterHandshake(SdamServerDescriptionManager.SdamIssue.specific(e, DefaultServer.this.sdam.context(connection)));
                } catch (Exception suppressed) {
                    e.addSuppressed(suppressed);
                }
                if (e instanceof MongoWriteConcernWithResponseException) {
                    return (T)((MongoWriteConcernWithResponseException)e).getResponse();
                }
                if (e instanceof MongoSocketException && sessionContext.hasSession()) {
                    sessionContext.markSessionDirty();
                }
                throw e;
            }
        }

        @Override
        public <T> void executeAsync(CommandProtocol<T> protocol, InternalConnection connection, SessionContext sessionContext, SingleResultCallback<T> callback) {
            protocol.sessionContext(new ClusterClockAdvancingSessionContext(sessionContext, DefaultServer.this.clusterClock));
            protocol.executeAsync(connection, ErrorHandlingResultCallback.errorHandlingCallback((result, t) -> {
                if (t != null) {
                    try {
                        DefaultServer.this.sdam.handleExceptionAfterHandshake(SdamServerDescriptionManager.SdamIssue.specific(t, DefaultServer.this.sdam.context(connection)));
                    } catch (Exception suppressed) {
                        t.addSuppressed(suppressed);
                    } finally {
                        if (t instanceof MongoWriteConcernWithResponseException) {
                            callback.onResult(((MongoWriteConcernWithResponseException)t).getResponse(), null);
                        } else {
                            if (t instanceof MongoSocketException && sessionContext.hasSession()) {
                                sessionContext.markSessionDirty();
                            }
                            callback.onResult(null, t);
                        }
                    }
                } else {
                    callback.onResult(result, null);
                }
            }, LOGGER));
        }
    }

    private static final class OperationCountTrackingConnection
    implements Connection {
        private final DefaultServer server;
        private final Connection wrapped;

        static Connection decorate(DefaultServer server, Connection connection) {
            return server.operationCount() < 0 ? connection : new OperationCountTrackingConnection(server, connection);
        }

        private OperationCountTrackingConnection(DefaultServer server, Connection connection) {
            this.server = server;
            this.wrapped = connection;
        }

        @Override
        public int getCount() {
            return this.wrapped.getCount();
        }

        @Override
        public int release() {
            int count = this.wrapped.release();
            if (count == 0) {
                this.server.operationEnd();
            }
            return count;
        }

        @Override
        public Connection retain() {
            this.wrapped.retain();
            return this;
        }

        @Override
        public ConnectionDescription getDescription() {
            return this.wrapped.getDescription();
        }

        @Override
        public <T> T command(String database, BsonDocument command, FieldNameValidator fieldNameValidator, @Nullable ReadPreference readPreference, Decoder<T> commandResultDecoder, BindingContext context) {
            return this.wrapped.command(database, command, fieldNameValidator, readPreference, commandResultDecoder, context);
        }

        @Override
        public <T> T command(String database, BsonDocument command, FieldNameValidator commandFieldNameValidator, @Nullable ReadPreference readPreference, Decoder<T> commandResultDecoder, BindingContext context, boolean responseExpected, @Nullable SplittablePayload payload, @Nullable FieldNameValidator payloadFieldNameValidator) {
            return this.wrapped.command(database, command, commandFieldNameValidator, readPreference, commandResultDecoder, context, responseExpected, payload, payloadFieldNameValidator);
        }

        @Override
        public void markAsPinned(Connection.PinningMode pinningMode) {
            this.wrapped.markAsPinned(pinningMode);
        }
    }

    private static final class AsyncOperationCountTrackingConnection
    implements AsyncConnection {
        private final DefaultServer server;
        private final AsyncConnection wrapped;

        static AsyncConnection decorate(DefaultServer server, AsyncConnection connection) {
            return server.operationCount() < 0 ? connection : new AsyncOperationCountTrackingConnection(server, connection);
        }

        AsyncOperationCountTrackingConnection(DefaultServer server, AsyncConnection connection) {
            this.server = server;
            this.wrapped = connection;
        }

        @Override
        public int getCount() {
            return this.wrapped.getCount();
        }

        @Override
        public int release() {
            int count = this.wrapped.release();
            if (count == 0) {
                this.server.operationEnd();
            }
            return count;
        }

        @Override
        public AsyncConnection retain() {
            this.wrapped.retain();
            return this;
        }

        @Override
        public ConnectionDescription getDescription() {
            return this.wrapped.getDescription();
        }

        @Override
        public <T> void commandAsync(String database, BsonDocument command, FieldNameValidator fieldNameValidator, @Nullable ReadPreference readPreference, Decoder<T> commandResultDecoder, BindingContext context, SingleResultCallback<T> callback) {
            this.wrapped.commandAsync(database, command, fieldNameValidator, readPreference, commandResultDecoder, context, callback);
        }

        @Override
        public <T> void commandAsync(String database, BsonDocument command, FieldNameValidator commandFieldNameValidator, @Nullable ReadPreference readPreference, Decoder<T> commandResultDecoder, BindingContext context, boolean responseExpected, @Nullable SplittablePayload payload, @Nullable FieldNameValidator payloadFieldNameValidator, SingleResultCallback<T> callback) {
            this.wrapped.commandAsync(database, command, commandFieldNameValidator, readPreference, commandResultDecoder, context, responseExpected, payload, payloadFieldNameValidator, callback);
        }

        @Override
        public void markAsPinned(Connection.PinningMode pinningMode) {
            this.wrapped.markAsPinned(pinningMode);
        }
    }
}

