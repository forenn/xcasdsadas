/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

public interface PropertySerialization<T> {
    public boolean shouldSerialize(T var1);

    default public boolean inline() {
        return false;
    }
}

