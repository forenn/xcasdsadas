/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;

final class ServerTypeHelper {
    static boolean isDataBearing(ServerType serverType) {
        switch (serverType) {
            case STANDALONE: 
            case REPLICA_SET_PRIMARY: 
            case REPLICA_SET_SECONDARY: 
            case SHARD_ROUTER: 
            case LOAD_BALANCER: {
                return true;
            }
            case REPLICA_SET_ARBITER: 
            case REPLICA_SET_OTHER: 
            case REPLICA_SET_GHOST: 
            case UNKNOWN: {
                return false;
            }
        }
        throw new AssertionError();
    }

    private ServerTypeHelper() {
        throw new AssertionError();
    }
}

