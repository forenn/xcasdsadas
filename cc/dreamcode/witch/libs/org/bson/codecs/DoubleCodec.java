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

public class DoubleCodec
implements Codec<Double> {
    @Override
    public void encode(BsonWriter writer, Double value, EncoderContext encoderContext) {
        writer.writeDouble(value);
    }

    @Override
    public Double decode(BsonReader reader, DecoderContext decoderContext) {
        return NumberCodecHelper.decodeDouble(reader);
    }

    @Override
    public Class<Double> getEncoderClass() {
        return Double.class;
    }
}

