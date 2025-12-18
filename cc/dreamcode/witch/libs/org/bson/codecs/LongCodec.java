/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.NumberCodecHelper;

public class LongCodec
implements Codec<Long> {
    @Override
    public void encode(BsonWriter writer, Long value, EncoderContext encoderContext) {
        writer.writeInt64(value);
    }

    @Override
    public Long decode(BsonReader reader, DecoderContext decoderContext) {
        return NumberCodecHelper.decodeLong(reader);
    }

    @Override
    public Class<Long> getEncoderClass() {
        return Long.class;
    }
}

