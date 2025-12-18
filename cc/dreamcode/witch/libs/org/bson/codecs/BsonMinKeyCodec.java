/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonMinKey;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonMinKeyCodec
implements Codec<BsonMinKey> {
    @Override
    public void encode(BsonWriter writer, BsonMinKey value, EncoderContext encoderContext) {
        writer.writeMinKey();
    }

    @Override
    public BsonMinKey decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readMinKey();
        return new BsonMinKey();
    }

    @Override
    public Class<BsonMinKey> getEncoderClass() {
        return BsonMinKey.class;
    }
}

