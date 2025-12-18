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

public class ByteArrayCodec
implements Codec<byte[]> {
    @Override
    public void encode(BsonWriter writer, byte[] value, EncoderContext encoderContext) {
        writer.writeBinaryData(new BsonBinary(value));
    }

    @Override
    public byte[] decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readBinaryData().getData();
    }

    @Override
    public Class<byte[]> getEncoderClass() {
        return byte[].class;
    }
}

