/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.AbstractMapCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import java.util.Map;

class ParameterizedMapCodec<T, M extends Map<String, T>>
extends AbstractMapCodec<T, M> {
    private final Codec<T> codec;

    ParameterizedMapCodec(Codec<T> codec, Class<M> clazz) {
        super(clazz);
        this.codec = codec;
    }

    @Override
    T readValue(BsonReader reader, DecoderContext decoderContext) {
        return decoderContext.decodeWithChildContext(this.codec, reader);
    }

    @Override
    void writeValue(BsonWriter writer, T value, EncoderContext encoderContext) {
        encoderContext.encodeWithChildContext(this.codec, writer, value);
    }
}

