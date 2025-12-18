/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterType;

public enum ServerType {
    STANDALONE{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.STANDALONE;
        }
    }
    ,
    REPLICA_SET_PRIMARY{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.REPLICA_SET;
        }
    }
    ,
    REPLICA_SET_SECONDARY{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.REPLICA_SET;
        }
    }
    ,
    REPLICA_SET_ARBITER{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.REPLICA_SET;
        }
    }
    ,
    REPLICA_SET_OTHER{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.REPLICA_SET;
        }
    }
    ,
    REPLICA_SET_GHOST{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.REPLICA_SET;
        }
    }
    ,
    SHARD_ROUTER{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.SHARDED;
        }
    }
    ,
    LOAD_BALANCER{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.LOAD_BALANCED;
        }
    }
    ,
    UNKNOWN{

        @Override
        public ClusterType getClusterType() {
            return ClusterType.UNKNOWN;
        }
    };


    public abstract ClusterType getClusterType();
}

