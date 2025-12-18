/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyModel;

public interface InstanceCreator<T> {
    public <S> void set(S var1, PropertyModel<S> var2);

    public T getInstance();
}

