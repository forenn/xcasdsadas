/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonDbPointer;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonDBPointerCodec
implements Codec<BsonDbPointer> {
    @Override
    public BsonDbPointer decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readDBPointer();
    }

    @Override
    public void encode(BsonWriter writer, BsonDbPointer value, EncoderContext encoderContext) {
        writer.writeDBPointer(value);
    }

    @Override
    public Class<BsonDbPointer> getEncoderClass() {
        return BsonDbPointer.class;
    }
}

