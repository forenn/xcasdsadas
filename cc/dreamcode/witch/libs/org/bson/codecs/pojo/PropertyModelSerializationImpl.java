/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertySerialization;

class PropertyModelSerializationImpl<T>
implements PropertySerialization<T> {
    PropertyModelSerializationImpl() {
    }

    @Override
    public boolean shouldSerialize(T value) {
        return value != null;
    }
}

