/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;

public final class ConnectionCheckOutStartedEvent {
    private final ServerId serverId;
    private final long operationId;

    public ConnectionCheckOutStartedEvent(ServerId serverId, long operationId) {
        this.serverId = Assertions.notNull("serverId", serverId);
        this.operationId = operationId;
    }

    public ServerId getServerId() {
        return this.serverId;
    }

    public long getOperationId() {
        return this.operationId;
    }

    public String toString() {
        return "ConnectionCheckOutStartedEvent{server=" + this.serverId.getAddress() + ", clusterId=" + this.serverId.getClusterId() + ", operationId=" + this.operationId + '}';
    }
}

