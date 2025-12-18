/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertySerialization;

class PropertyModelSerializationInlineImpl<T>
implements PropertySerialization<T> {
    private final PropertySerialization<T> wrapped;

    PropertyModelSerializationInlineImpl(PropertySerialization<T> wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public boolean shouldSerialize(T value) {
        return this.wrapped.shouldSerialize(value);
    }

    @Override
    public boolean inline() {
        return true;
    }
}

