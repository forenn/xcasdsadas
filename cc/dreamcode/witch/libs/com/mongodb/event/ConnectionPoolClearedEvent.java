/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

public final class ConnectionPoolClearedEvent {
    private final ServerId serverId;
    @Nullable
    private final ObjectId serviceId;

    public ConnectionPoolClearedEvent(ServerId serverId) {
        this(serverId, null);
    }

    public ConnectionPoolClearedEvent(ServerId serverId, @Nullable ObjectId serviceId) {
        this.serverId = Assertions.notNull("serverId", serverId);
        this.serviceId = serviceId;
    }

    public ServerId getServerId() {
        return this.serverId;
    }

    @Nullable
    public ObjectId getServiceId() {
        return this.serviceId;
    }

    public String toString() {
        return "ConnectionPoolClearedEvent{serverId=" + this.serverId + ", serviceId=" + this.serviceId + '}';
    }
}

