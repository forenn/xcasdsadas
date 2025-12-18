/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonNull;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonNullCodec
implements Codec<BsonNull> {
    @Override
    public BsonNull decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readNull();
        return BsonNull.VALUE;
    }

    @Override
    public void encode(BsonWriter writer, BsonNull value, EncoderContext encoderContext) {
        writer.writeNull();
    }

    @Override
    public Class<BsonNull> getEncoderClass() {
        return BsonNull.class;
    }
}

