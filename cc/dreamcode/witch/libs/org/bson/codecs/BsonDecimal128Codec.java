/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonDecimal128;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonDecimal128Codec
implements Codec<BsonDecimal128> {
    @Override
    public BsonDecimal128 decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonDecimal128(reader.readDecimal128());
    }

    @Override
    public void encode(BsonWriter writer, BsonDecimal128 value, EncoderContext encoderContext) {
        writer.writeDecimal128(value.getValue());
    }

    @Override
    public Class<BsonDecimal128> getEncoderClass() {
        return BsonDecimal128.class;
    }
}

