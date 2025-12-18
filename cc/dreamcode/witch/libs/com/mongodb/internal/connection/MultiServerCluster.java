/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AbstractMultiServerCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServerFactory;

public final class MultiServerCluster
extends AbstractMultiServerCluster {
    public MultiServerCluster(ClusterId clusterId, ClusterSettings settings, ClusterableServerFactory serverFactory) {
        super(clusterId, settings, serverFactory);
        Assertions.isTrue("srvHost is null", settings.getSrvHost() == null);
        this.initialize(settings.getHosts());
    }
}

