/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonBoolean;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonBooleanCodec
implements Codec<BsonBoolean> {
    @Override
    public BsonBoolean decode(BsonReader reader, DecoderContext decoderContext) {
        boolean value = reader.readBoolean();
        return BsonBoolean.valueOf(value);
    }

    @Override
    public void encode(BsonWriter writer, BsonBoolean value, EncoderContext encoderContext) {
        writer.writeBoolean(value.getValue());
    }

    @Override
    public Class<BsonBoolean> getEncoderClass() {
        return BsonBoolean.class;
    }
}

