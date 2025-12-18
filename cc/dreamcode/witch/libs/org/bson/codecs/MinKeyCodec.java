/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.types.MinKey;

public class MinKeyCodec
implements Codec<MinKey> {
    @Override
    public void encode(BsonWriter writer, MinKey value, EncoderContext encoderContext) {
        writer.writeMinKey();
    }

    @Override
    public MinKey decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readMinKey();
        return new MinKey();
    }

    @Override
    public Class<MinKey> getEncoderClass() {
        return MinKey.class;
    }
}

