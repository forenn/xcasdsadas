/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerDescriptionChangedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerListener;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Cluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ConnectionPool;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.EventHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SdamServerDescriptionManager;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerDescriptionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerMonitor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerTypeHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.TopologyVersionHelper;

@ThreadSafe
final class DefaultSdamServerDescriptionManager
implements SdamServerDescriptionManager {
    private final Cluster cluster;
    private final ServerId serverId;
    private final ServerListener serverListener;
    private final ServerMonitor serverMonitor;
    private final ConnectionPool connectionPool;
    private final ClusterConnectionMode connectionMode;
    private volatile ServerDescription description;

    DefaultSdamServerDescriptionManager(Cluster cluster, ServerId serverId, ServerListener serverListener, ServerMonitor serverMonitor, ConnectionPool connectionPool, ClusterConnectionMode connectionMode) {
        this.cluster = cluster;
        this.serverId = Assertions.assertNotNull(serverId);
        this.serverListener = Assertions.assertNotNull(serverListener);
        this.serverMonitor = Assertions.assertNotNull(serverMonitor);
        this.connectionPool = Assertions.assertNotNull(connectionPool);
        this.connectionMode = Assertions.assertNotNull(connectionMode);
        this.description = ServerDescriptionHelper.unknownConnectingServerDescription(serverId, null);
    }

    @Override
    public void update(ServerDescription candidateDescription) {
        this.cluster.withLock(() -> {
            if (TopologyVersionHelper.newer(this.description.getTopologyVersion(), candidateDescription.getTopologyVersion())) {
                return;
            }
            ServerType newServerType = candidateDescription.getType();
            boolean markedPoolReady = false;
            if (ServerTypeHelper.isDataBearing(newServerType) || newServerType != ServerType.UNKNOWN && this.connectionMode == ClusterConnectionMode.SINGLE) {
                this.connectionPool.ready();
                markedPoolReady = true;
            }
            this.updateDescription(candidateDescription);
            Throwable candidateDescriptionException = candidateDescription.getException();
            if (candidateDescriptionException != null) {
                Assertions.assertTrue(newServerType == ServerType.UNKNOWN);
                Assertions.assertFalse(markedPoolReady);
                this.connectionPool.invalidate(candidateDescriptionException);
            }
        });
    }

    @Override
    public void handleExceptionBeforeHandshake(SdamServerDescriptionManager.SdamIssue sdamIssue) {
        this.cluster.withLock(() -> this.handleException(sdamIssue, true));
    }

    @Override
    public void handleExceptionAfterHandshake(SdamServerDescriptionManager.SdamIssue sdamIssue) {
        this.cluster.withLock(() -> this.handleException(sdamIssue, false));
    }

    @Override
    public SdamServerDescriptionManager.SdamIssue.Context context() {
        return new SdamServerDescriptionManager.SdamIssue.Context(this.serverId, this.connectionPool.getGeneration(), this.description.getMaxWireVersion());
    }

    @Override
    public SdamServerDescriptionManager.SdamIssue.Context context(InternalConnection connection) {
        return new SdamServerDescriptionManager.SdamIssue.Context(this.serverId, connection.getGeneration(), connection.getDescription().getMaxWireVersion());
    }

    private void updateDescription(ServerDescription newDescription) {
        ServerDescription previousDescription = this.description;
        this.description = newDescription;
        ServerDescriptionChangedEvent serverDescriptionChangedEvent = new ServerDescriptionChangedEvent(this.serverId, newDescription, previousDescription);
        if (!EventHelper.wouldDescriptionsGenerateEquivalentEvents(newDescription, previousDescription)) {
            this.serverListener.serverDescriptionChanged(serverDescriptionChangedEvent);
        }
        this.cluster.onChange(serverDescriptionChangedEvent);
    }

    private void handleException(SdamServerDescriptionManager.SdamIssue sdamIssue, boolean beforeHandshake) {
        if (sdamIssue.stale(this.connectionPool, this.description)) {
            return;
        }
        if (sdamIssue.relatedToStateChange()) {
            this.updateDescription(sdamIssue.serverDescription());
            if (sdamIssue.serverIsLessThanVersionFourDotTwo() || sdamIssue.relatedToShutdown()) {
                this.connectionPool.invalidate(sdamIssue.exception().orElse(null));
            }
            this.serverMonitor.connect();
        } else if (sdamIssue.relatedToNetworkNotTimeout() || beforeHandshake && (sdamIssue.relatedToNetworkTimeout() || sdamIssue.relatedToAuth())) {
            this.updateDescription(sdamIssue.serverDescription());
            this.connectionPool.invalidate(sdamIssue.exception().orElse(null));
            this.serverMonitor.cancelCurrentCheck();
        } else if (sdamIssue.relatedToWriteConcern() || !sdamIssue.specific()) {
            this.updateDescription(sdamIssue.serverDescription());
            if (sdamIssue.serverIsLessThanVersionFourDotTwo()) {
                this.connectionPool.invalidate(sdamIssue.exception().orElse(null));
            }
            this.serverMonitor.connect();
        }
    }
}

