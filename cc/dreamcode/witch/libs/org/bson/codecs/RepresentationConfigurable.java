/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;

public interface RepresentationConfigurable<T> {
    public BsonType getRepresentation();

    public Codec<T> withRepresentation(BsonType var1);
}

