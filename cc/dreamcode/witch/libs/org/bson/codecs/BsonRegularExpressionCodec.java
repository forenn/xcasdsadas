/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonRegularExpression;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonRegularExpressionCodec
implements Codec<BsonRegularExpression> {
    @Override
    public BsonRegularExpression decode(BsonReader reader, DecoderContext decoderContext) {
        return reader.readRegularExpression();
    }

    @Override
    public void encode(BsonWriter writer, BsonRegularExpression value, EncoderContext encoderContext) {
        writer.writeRegularExpression(value);
    }

    @Override
    public Class<BsonRegularExpression> getEncoderClass() {
        return BsonRegularExpression.class;
    }
}

