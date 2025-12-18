/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionId;

public final class ServerHeartbeatStartedEvent {
    private final ConnectionId connectionId;
    private final boolean awaited;

    public ServerHeartbeatStartedEvent(ConnectionId connectionId, boolean awaited) {
        this.connectionId = Assertions.notNull("connectionId", connectionId);
        this.awaited = awaited;
    }

    @Deprecated
    public ServerHeartbeatStartedEvent(ConnectionId connectionId) {
        this(connectionId, false);
    }

    public ConnectionId getConnectionId() {
        return this.connectionId;
    }

    public boolean isAwaited() {
        return this.awaited;
    }

    public String toString() {
        return "ServerHeartbeatStartedEvent{connectionId=" + this.connectionId + ", server=" + this.connectionId.getServerId().getAddress() + ", clusterId=" + this.connectionId.getServerId().getClusterId() + ", awaited=" + this.awaited + "} " + super.toString();
    }
}

