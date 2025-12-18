/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import java.util.concurrent.atomic.AtomicBoolean;

public class AtomicBooleanCodec
implements Codec<AtomicBoolean> {
    @Override
    public void encode(BsonWriter writer, AtomicBoolean value, EncoderContext encoderContext) {
        writer.writeBoolean(value.get());
    }

    @Override
    public AtomicBoolean decode(BsonReader reader, DecoderContext decoderContext) {
        return new AtomicBoolean(reader.readBoolean());
    }

    @Override
    public Class<AtomicBoolean> getEncoderClass() {
        return AtomicBoolean.class;
    }
}

