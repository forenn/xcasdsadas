/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import java.util.List;

public interface TypeWithTypeParameters<T> {
    public Class<T> getType();

    public List<? extends TypeWithTypeParameters<?>> getTypeParameters();
}

