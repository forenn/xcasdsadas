/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.DiscriminatorLookup;

abstract class PojoCodec<T>
implements Codec<T> {
    PojoCodec() {
    }

    abstract ClassModel<T> getClassModel();

    abstract DiscriminatorLookup getDiscriminatorLookup();
}

