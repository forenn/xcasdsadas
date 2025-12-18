/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.types.MaxKey;

public class MaxKeyCodec
implements Codec<MaxKey> {
    @Override
    public void encode(BsonWriter writer, MaxKey value, EncoderContext encoderContext) {
        writer.writeMaxKey();
    }

    @Override
    public MaxKey decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readMaxKey();
        return new MaxKey();
    }

    @Override
    public Class<MaxKey> getEncoderClass() {
        return MaxKey.class;
    }
}

