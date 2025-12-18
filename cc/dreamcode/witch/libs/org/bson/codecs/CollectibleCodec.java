/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;

public interface CollectibleCodec<T>
extends Codec<T> {
    public T generateIdIfAbsentFromDocument(T var1);

    public boolean documentHasId(T var1);

    public BsonValue getDocumentId(T var1);
}

