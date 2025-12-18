/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonBinaryCodec
implements Codec<BsonBinary> {
    @Override
    public void encode(BsonWriter writer, BsonBinary value, EncoderContext encoderContext) {
        writer.writeBinaryData(value);
    }

    @Override
    public BsonBinary decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readBinaryData();
    }

    @Override
    public Class<BsonBinary> getEncoderClass() {
        return BsonBinary.class;
    }
}

