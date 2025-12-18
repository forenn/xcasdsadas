/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoCommandException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNodeIsRecoveringException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNotPrimaryException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSecurityException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketReadTimeoutException;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ConnectionPool;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MongoWriteConcernWithResponseException;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerDescriptionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.TopologyVersionHelper;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.Optional;

@ThreadSafe
interface SdamServerDescriptionManager {
    public void update(ServerDescription var1);

    public void handleExceptionBeforeHandshake(SdamIssue var1);

    public void handleExceptionAfterHandshake(SdamIssue var1);

    public SdamIssue.Context context();

    public SdamIssue.Context context(InternalConnection var1);

    @ThreadSafe
    public static final class SdamIssue {
        @Nullable
        private final Throwable exception;
        private final Context context;

        private SdamIssue(@Nullable Throwable exception, Context context) {
            this.exception = exception;
            this.context = Assertions.assertNotNull(context);
        }

        static SdamIssue specific(Throwable exception, Context context) {
            return new SdamIssue(Assertions.assertNotNull(exception), Assertions.assertNotNull(context));
        }

        static SdamIssue unspecified(Context context) {
            return new SdamIssue(null, Assertions.assertNotNull(context));
        }

        Optional<Throwable> exception() {
            return Optional.ofNullable(this.exception);
        }

        boolean specific() {
            return this.exception != null;
        }

        ServerDescription serverDescription() {
            return ServerDescriptionHelper.unknownConnectingServerDescription(this.context.serverId(), this.exception);
        }

        boolean serverIsLessThanVersionFourDotTwo() {
            return this.context.serverIsLessThanVersionFourDotTwo();
        }

        boolean stale(ConnectionPool connectionPool, ServerDescription currentServerDescription) {
            return this.context.stale(connectionPool) || SdamIssue.stale(this.exception, currentServerDescription);
        }

        boolean relatedToStateChange() {
            return this.exception instanceof MongoNotPrimaryException || this.exception instanceof MongoNodeIsRecoveringException;
        }

        boolean relatedToShutdown() {
            Assertions.assertTrue(this.relatedToStateChange());
            if (this.exception instanceof MongoCommandException) {
                return ClusterableServer.SHUTDOWN_CODES.contains(((MongoCommandException)this.exception).getErrorCode());
            }
            return false;
        }

        boolean relatedToNetworkTimeout() {
            return this.exception instanceof MongoSocketReadTimeoutException;
        }

        boolean relatedToNetworkNotTimeout() {
            return this.exception instanceof MongoSocketException && !this.relatedToNetworkTimeout();
        }

        boolean relatedToAuth() {
            return this.exception instanceof MongoSecurityException;
        }

        boolean relatedToWriteConcern() {
            return this.exception instanceof MongoWriteConcernWithResponseException;
        }

        private static boolean stale(@Nullable Throwable t, ServerDescription currentServerDescription) {
            return TopologyVersionHelper.topologyVersion(t).map(candidateTopologyVersion -> TopologyVersionHelper.newerOrEqual(currentServerDescription.getTopologyVersion(), candidateTopologyVersion)).orElse(false);
        }

        @Immutable
        static final class Context {
            private final ServerId serverId;
            private final int connectionPoolGeneration;
            private final int serverMaxWireVersion;

            Context(ServerId serverId, int connectionPoolGeneration, int serverMaxWireVersion) {
                this.serverId = Assertions.assertNotNull(serverId);
                this.connectionPoolGeneration = connectionPoolGeneration;
                this.serverMaxWireVersion = serverMaxWireVersion;
            }

            private boolean serverIsLessThanVersionFourDotTwo() {
                return this.serverMaxWireVersion < 8;
            }

            private boolean stale(ConnectionPool connectionPool) {
                return this.connectionPoolGeneration < connectionPool.getGeneration();
            }

            private ServerId serverId() {
                return this.serverId;
            }
        }
    }
}

