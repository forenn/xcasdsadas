/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterType;
import java.util.Collection;

interface DnsSrvRecordInitializer {
    public void initialize(Collection<ServerAddress> var1);

    public void initialize(MongoException var1);

    public ClusterType getClusterType();
}

