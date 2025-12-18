/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.AbstractCollectionCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import java.util.Collection;

class ParameterizedCollectionCodec<T, C extends Collection<T>>
extends AbstractCollectionCodec<T, C> {
    private final Codec<T> codec;

    ParameterizedCollectionCodec(Codec<T> codec, Class<C> clazz) {
        super(clazz);
        this.codec = codec;
    }

    @Override
    T readValue(BsonReader reader, DecoderContext decoderContext) {
        return decoderContext.decodeWithChildContext(this.codec, reader);
    }

    @Override
    void writeValue(BsonWriter writer, T cur, EncoderContext encoderContext) {
        encoderContext.encodeWithChildContext(this.codec, writer, cur);
    }
}

