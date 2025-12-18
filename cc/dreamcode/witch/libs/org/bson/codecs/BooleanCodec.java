/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BooleanCodec
implements Codec<Boolean> {
    @Override
    public void encode(BsonWriter writer, Boolean value, EncoderContext encoderContext) {
        writer.writeBoolean(value);
    }

    @Override
    public Boolean decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readBoolean();
    }

    @Override
    public Class<Boolean> getEncoderClass() {
        return Boolean.class;
    }
}

