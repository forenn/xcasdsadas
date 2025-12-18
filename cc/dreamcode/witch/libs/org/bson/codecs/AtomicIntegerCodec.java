/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.NumberCodecHelper;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerCodec
implements Codec<AtomicInteger> {
    @Override
    public void encode(BsonWriter writer, AtomicInteger value, EncoderContext encoderContext) {
        writer.writeInt32(value.intValue());
    }

    @Override
    public AtomicInteger decode(BsonReader reader, DecoderContext decoderContext) {
        return new AtomicInteger(NumberCodecHelper.decodeInt(reader));
    }

    @Override
    public Class<AtomicInteger> getEncoderClass() {
        return AtomicInteger.class;
    }
}

