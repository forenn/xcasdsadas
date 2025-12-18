/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonDateTime;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonDateTimeCodec
implements Codec<BsonDateTime> {
    @Override
    public BsonDateTime decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonDateTime(reader.readDateTime());
    }

    @Override
    public void encode(BsonWriter writer, BsonDateTime value, EncoderContext encoderContext) {
        writer.writeDateTime(value.getValue());
    }

    @Override
    public Class<BsonDateTime> getEncoderClass() {
        return BsonDateTime.class;
    }
}

