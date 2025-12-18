/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonDouble;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonDoubleCodec
implements Codec<BsonDouble> {
    @Override
    public BsonDouble decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonDouble(reader.readDouble());
    }

    @Override
    public void encode(BsonWriter writer, BsonDouble value, EncoderContext encoderContext) {
        writer.writeDouble(value.getValue());
    }

    @Override
    public Class<BsonDouble> getEncoderClass() {
        return BsonDouble.class;
    }
}

