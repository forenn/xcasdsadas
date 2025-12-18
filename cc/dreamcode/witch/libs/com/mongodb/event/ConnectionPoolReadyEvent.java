/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;

public final class ConnectionPoolReadyEvent {
    private final ServerId serverId;

    public ConnectionPoolReadyEvent(ServerId serverId) {
        this.serverId = Assertions.assertNotNull(serverId);
    }

    public ServerId getServerId() {
        return this.serverId;
    }

    public String toString() {
        return "ConnectionPoolReadyEvent{serverId=" + this.serverId + '}';
    }
}

