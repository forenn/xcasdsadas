/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterDescription;

public class MongoIncompatibleDriverException
extends MongoException {
    private static final long serialVersionUID = -5213381354402601890L;
    private final ClusterDescription clusterDescription;

    public MongoIncompatibleDriverException(String message, ClusterDescription clusterDescription) {
        super(message);
        this.clusterDescription = clusterDescription;
    }

    public ClusterDescription getClusterDescription() {
        return this.clusterDescription;
    }
}

