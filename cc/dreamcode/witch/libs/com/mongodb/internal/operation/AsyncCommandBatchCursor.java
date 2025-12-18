/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.MongoCommandException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.AsyncAggregateResponseBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.AsyncCallbackSupplier;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.AsyncConnectionSource;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AsyncConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Connection;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.AsyncOperationHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CommandBatchCursorHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CommandCursorResult;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CommandResultDocumentCodec;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CursorResourceManager;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

class AsyncCommandBatchCursor<T>
implements AsyncAggregateResponseBatchCursor<T> {
    private final MongoNamespace namespace;
    private final long maxTimeMS;
    private final Decoder<T> decoder;
    @Nullable
    private final BsonValue comment;
    private final int maxWireVersion;
    private final boolean firstBatchEmpty;
    private final ResourceManager resourceManager;
    private final AtomicBoolean processedInitial = new AtomicBoolean();
    private int batchSize;
    private volatile CommandCursorResult<T> commandCursorResult;

    AsyncCommandBatchCursor(BsonDocument commandCursorDocument, int batchSize, long maxTimeMS, Decoder<T> decoder, @Nullable BsonValue comment, AsyncConnectionSource connectionSource, AsyncConnection connection) {
        ConnectionDescription connectionDescription = connection.getDescription();
        this.commandCursorResult = this.toCommandCursorResult(connectionDescription.getServerAddress(), "firstBatch", commandCursorDocument);
        this.namespace = this.commandCursorResult.getNamespace();
        this.batchSize = batchSize;
        this.maxTimeMS = maxTimeMS;
        this.decoder = decoder;
        this.comment = comment;
        this.maxWireVersion = connectionDescription.getMaxWireVersion();
        this.firstBatchEmpty = this.commandCursorResult.getResults().isEmpty();
        AsyncConnection connectionToPin = connectionSource.getServerDescription().getType() == ServerType.LOAD_BALANCER ? connection : null;
        this.resourceManager = new ResourceManager(this.namespace, connectionSource, connectionToPin, this.commandCursorResult.getServerCursor());
    }

    @Override
    public void next(SingleResultCallback<List<T>> callback) {
        this.resourceManager.execute(funcCallback -> {
            ServerCursor localServerCursor = this.resourceManager.getServerCursor();
            boolean serverCursorIsNull = localServerCursor == null;
            List batchResults = Collections.emptyList();
            if (!this.processedInitial.getAndSet(true) && !this.firstBatchEmpty) {
                batchResults = this.commandCursorResult.getResults();
            }
            if (serverCursorIsNull || !batchResults.isEmpty()) {
                funcCallback.onResult(batchResults, null);
            } else {
                this.getMore(localServerCursor, funcCallback);
            }
        }, callback);
    }

    @Override
    public boolean isClosed() {
        return !this.resourceManager.operable();
    }

    @Override
    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    @Override
    public int getBatchSize() {
        return this.batchSize;
    }

    @Override
    public void close() {
        this.resourceManager.close();
    }

    @Nullable
    ServerCursor getServerCursor() {
        if (!this.resourceManager.operable()) {
            return null;
        }
        return this.resourceManager.getServerCursor();
    }

    @Override
    public BsonDocument getPostBatchResumeToken() {
        return this.commandCursorResult.getPostBatchResumeToken();
    }

    @Override
    public BsonTimestamp getOperationTime() {
        return this.commandCursorResult.getOperationTime();
    }

    @Override
    public boolean isFirstBatchEmpty() {
        return this.firstBatchEmpty;
    }

    @Override
    public int getMaxWireVersion() {
        return this.maxWireVersion;
    }

    private void getMore(ServerCursor cursor, SingleResultCallback<List<T>> callback) {
        this.resourceManager.executeWithConnection((connection, wrappedCallback) -> this.getMoreLoop(Assertions.assertNotNull(connection), cursor, wrappedCallback), callback);
    }

    private void getMoreLoop(AsyncConnection connection, ServerCursor serverCursor, SingleResultCallback<List<T>> callback) {
        connection.commandAsync(this.namespace.getDatabaseName(), CommandBatchCursorHelper.getMoreCommandDocument(serverCursor.getId(), connection.getDescription(), this.namespace, this.batchSize, this.maxTimeMS, this.comment), CommandBatchCursorHelper.NO_OP_FIELD_NAME_VALIDATOR, ReadPreference.primary(), CommandResultDocumentCodec.create(this.decoder, "nextBatch"), Assertions.assertNotNull((AsyncConnectionSource)this.resourceManager.getConnectionSource()), (commandResult, t) -> {
            if (t != null) {
                Throwable translatedException = t instanceof MongoCommandException ? CommandBatchCursorHelper.translateCommandException((MongoCommandException)t, serverCursor) : t;
                callback.onResult(null, translatedException);
                return;
            }
            this.commandCursorResult = this.toCommandCursorResult(connection.getDescription().getServerAddress(), "nextBatch", Assertions.assertNotNull(commandResult));
            ServerCursor nextServerCursor = this.commandCursorResult.getServerCursor();
            this.resourceManager.setServerCursor(nextServerCursor);
            List<T> nextBatch = this.commandCursorResult.getResults();
            if (nextServerCursor == null || !nextBatch.isEmpty()) {
                callback.onResult(nextBatch, null);
                return;
            }
            if (!this.resourceManager.operable()) {
                callback.onResult(Collections.emptyList(), null);
                return;
            }
            this.getMoreLoop(connection, nextServerCursor, callback);
        });
    }

    private CommandCursorResult<T> toCommandCursorResult(ServerAddress serverAddress, String fieldNameContainingBatch, BsonDocument commandCursorDocument) {
        CommandCursorResult commandCursorResult = new CommandCursorResult(serverAddress, fieldNameContainingBatch, commandCursorDocument);
        CommandBatchCursorHelper.logCommandCursorResult(commandCursorResult);
        return commandCursorResult;
    }

    @ThreadSafe
    private static final class ResourceManager
    extends CursorResourceManager<AsyncConnectionSource, AsyncConnection> {
        ResourceManager(MongoNamespace namespace, AsyncConnectionSource connectionSource, @Nullable AsyncConnection connectionToPin, @Nullable ServerCursor serverCursor) {
            super(namespace, connectionSource, connectionToPin, serverCursor);
        }

        <R> void execute(AsyncCallbackSupplier<R> operation, SingleResultCallback<R> callback) {
            boolean canStartOperation = Assertions.doesNotThrow(this::tryStartOperation);
            if (!canStartOperation) {
                callback.onResult(null, new IllegalStateException("Cursor has been closed"));
            } else {
                operation.whenComplete(() -> {
                    this.endOperation();
                    if (this.getServerCursor() == null) {
                        this.close();
                    }
                }).get(callback);
            }
        }

        @Override
        void markAsPinned(AsyncConnection connectionToPin, Connection.PinningMode pinningMode) {
            connectionToPin.markAsPinned(pinningMode);
        }

        @Override
        void doClose() {
            if (this.isSkipReleasingServerResourcesOnClose()) {
                this.unsetServerCursor();
            }
            if (this.getServerCursor() != null) {
                this.getConnection((connection, t) -> {
                    if (connection != null) {
                        this.releaseServerAndClientResources((AsyncConnection)connection);
                    } else {
                        this.unsetServerCursor();
                        this.releaseClientResources();
                    }
                });
            } else {
                this.releaseClientResources();
            }
        }

        <R> void executeWithConnection(AsyncOperationHelper.AsyncCallableConnectionWithCallback<R> callable, SingleResultCallback<R> callback) {
            this.getConnection((connection, t) -> {
                if (t != null) {
                    callback.onResult(null, t);
                    return;
                }
                callable.call(Assertions.assertNotNull(connection), (result, t1) -> {
                    if (t1 instanceof MongoSocketException) {
                        this.onCorruptedConnection(connection, (MongoSocketException)t1);
                    }
                    connection.release();
                    callback.onResult(result, t1);
                });
            });
        }

        private void getConnection(SingleResultCallback<AsyncConnection> callback) {
            Assertions.assertTrue(this.getState() != CursorResourceManager.State.IDLE);
            AsyncConnection pinnedConnection = (AsyncConnection)this.getPinnedConnection();
            if (pinnedConnection != null) {
                callback.onResult(Assertions.assertNotNull(pinnedConnection).retain(), null);
            } else {
                Assertions.assertNotNull((AsyncConnectionSource)this.getConnectionSource()).getConnection(callback);
            }
        }

        private void releaseServerAndClientResources(AsyncConnection connection) {
            AsyncCallbackSupplier callbackSupplier = funcCallback -> {
                ServerCursor localServerCursor = this.getServerCursor();
                if (localServerCursor != null) {
                    this.killServerCursor(this.getNamespace(), localServerCursor, connection, funcCallback);
                }
            };
            callbackSupplier.whenComplete(() -> {
                this.unsetServerCursor();
                this.releaseClientResources();
            }).whenComplete(connection::release).get((r, t) -> {});
        }

        private void killServerCursor(MongoNamespace namespace, ServerCursor localServerCursor, AsyncConnection localConnection, SingleResultCallback<Void> callback) {
            localConnection.commandAsync(namespace.getDatabaseName(), CommandBatchCursorHelper.getKillCursorsCommand(namespace, localServerCursor), CommandBatchCursorHelper.NO_OP_FIELD_NAME_VALIDATOR, ReadPreference.primary(), new BsonDocumentCodec(), Assertions.assertNotNull((AsyncConnectionSource)this.getConnectionSource()), (r, t) -> callback.onResult(null, null));
        }
    }
}

