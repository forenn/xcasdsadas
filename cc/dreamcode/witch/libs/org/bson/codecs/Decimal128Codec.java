/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.types.Decimal128;

public final class Decimal128Codec
implements Codec<Decimal128> {
    @Override
    public Decimal128 decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readDecimal128();
    }

    @Override
    public void encode(BsonWriter writer, Decimal128 value, EncoderContext encoderContext) {
        writer.writeDecimal128(value);
    }

    @Override
    public Class<Decimal128> getEncoderClass() {
        return Decimal128.class;
    }
}

