/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

public interface PropertyAccessor<T> {
    public <S> T get(S var1);

    public <S> void set(S var1, T var2);
}

