/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonTimestampCodec
implements Codec<BsonTimestamp> {
    @Override
    public void encode(BsonWriter writer, BsonTimestamp value, EncoderContext encoderContext) {
        writer.writeTimestamp(value);
    }

    @Override
    public BsonTimestamp decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readTimestamp();
    }

    @Override
    public Class<BsonTimestamp> getEncoderClass() {
        return BsonTimestamp.class;
    }
}

