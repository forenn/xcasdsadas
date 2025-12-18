/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonInt64Codec
implements Codec<BsonInt64> {
    @Override
    public BsonInt64 decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonInt64(reader.readInt64());
    }

    @Override
    public void encode(BsonWriter writer, BsonInt64 value, EncoderContext encoderContext) {
        writer.writeInt64(value.getValue());
    }

    @Override
    public Class<BsonInt64> getEncoderClass() {
        return BsonInt64.class;
    }
}

