/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.InstanceCreator;

public interface InstanceCreatorFactory<T> {
    public InstanceCreator<T> create();
}

