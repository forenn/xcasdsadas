/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlExpression;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

final class MqlExpressionCodec
implements Codec<MqlExpression> {
    private final CodecRegistry codecRegistry;

    MqlExpressionCodec(CodecRegistry codecRegistry) {
        this.codecRegistry = codecRegistry;
    }

    @Override
    public MqlExpression decode(BsonReader reader, DecoderContext decoderContext) {
        throw new UnsupportedOperationException("Decoding to an MqlExpression is not supported");
    }

    @Override
    public void encode(BsonWriter writer, MqlExpression value, EncoderContext encoderContext) {
        BsonValue bsonValue = value.toBsonValue(this.codecRegistry);
        Codec<?> codec = this.codecRegistry.get(bsonValue.getClass());
        codec.encode(writer, bsonValue, encoderContext);
    }

    @Override
    public Class<MqlExpression> getEncoderClass() {
        return MqlExpression.class;
    }
}

