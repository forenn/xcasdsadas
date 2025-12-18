/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ServerConnectionState;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.TopologyVersionHelper;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

final class ServerDescriptionHelper {
    static ServerDescription unknownConnectingServerDescription(ServerId serverId, @Nullable Throwable cause) {
        ServerDescription.Builder result = ServerDescription.builder().type(ServerType.UNKNOWN).state(ServerConnectionState.CONNECTING).address(serverId.getAddress());
        TopologyVersionHelper.topologyVersion(cause).ifPresent(result::topologyVersion);
        if (cause != null) {
            result.exception(cause);
        }
        return result.build();
    }

    private ServerDescriptionHelper() {
        throw new AssertionError();
    }
}

