/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonInt32Codec
implements Codec<BsonInt32> {
    @Override
    public BsonInt32 decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonInt32(reader.readInt32());
    }

    @Override
    public void encode(BsonWriter writer, BsonInt32 value, EncoderContext encoderContext) {
        writer.writeInt32(value.getValue());
    }

    @Override
    public Class<BsonInt32> getEncoderClass() {
        return BsonInt32.class;
    }
}

