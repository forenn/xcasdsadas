/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonString;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonStringCodec
implements Codec<BsonString> {
    @Override
    public BsonString decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonString(reader.readString());
    }

    @Override
    public void encode(BsonWriter writer, BsonString value, EncoderContext encoderContext) {
        writer.writeString(value.getValue());
    }

    @Override
    public Class<BsonString> getEncoderClass() {
        return BsonString.class;
    }
}

