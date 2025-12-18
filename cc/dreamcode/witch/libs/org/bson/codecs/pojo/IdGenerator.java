/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

public interface IdGenerator<T> {
    public T generate();

    public Class<T> getType();
}

