/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;

public class ClusteredIndexOptions {
    private final Bson key;
    private final boolean unique;
    private String name;

    public ClusteredIndexOptions(Bson key, boolean unique) {
        this.key = Assertions.notNull("key", key);
        this.unique = unique;
    }

    public Bson getKey() {
        return this.key;
    }

    public boolean isUnique() {
        return this.unique;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public ClusteredIndexOptions name(String name) {
        this.name = name;
        return this;
    }

    public String toString() {
        return "ClusteredIndexOptions{key=" + this.key + ", unique=" + this.unique + ", name='" + this.name + '\'' + '}';
    }
}

