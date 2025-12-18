/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.UuidRepresentation;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;

public interface OverridableUuidRepresentationCodec<T> {
    public Codec<T> withUuidRepresentation(UuidRepresentation var1);
}

