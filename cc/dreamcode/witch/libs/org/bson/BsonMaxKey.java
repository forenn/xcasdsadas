/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonValue;

public final class BsonMaxKey
extends BsonValue {
    @Override
    public BsonType getBsonType() {
        return BsonType.MAX_KEY;
    }

    public boolean equals(Object o) {
        return o instanceof BsonMaxKey;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "BsonMaxKey";
    }
}

