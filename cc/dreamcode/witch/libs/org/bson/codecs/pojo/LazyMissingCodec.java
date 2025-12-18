/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecConfigurationException;

class LazyMissingCodec<S>
implements Codec<S> {
    private final Class<S> clazz;
    private final CodecConfigurationException exception;

    LazyMissingCodec(Class<S> clazz, CodecConfigurationException exception) {
        this.clazz = clazz;
        this.exception = exception;
    }

    @Override
    public S decode(BsonReader reader, DecoderContext decoderContext) {
        throw this.exception;
    }

    @Override
    public void encode(BsonWriter writer, S value, EncoderContext encoderContext) {
        throw this.exception;
    }

    @Override
    public Class<S> getEncoderClass() {
        return this.clazz;
    }
}

