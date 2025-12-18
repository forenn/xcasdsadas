/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonValue;

public final class BsonMinKey
extends BsonValue {
    @Override
    public BsonType getBsonType() {
        return BsonType.MIN_KEY;
    }

    public boolean equals(Object o) {
        return o instanceof BsonMinKey;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "BsonMinKey";
    }
}

