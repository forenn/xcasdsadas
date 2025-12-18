/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.OperationType;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

final class OperationTypeCodec
implements Codec<OperationType> {
    OperationTypeCodec() {
    }

    @Override
    public OperationType decode(BsonReader reader, DecoderContext decoderContext) {
        return OperationType.fromString(reader.readString());
    }

    @Override
    public void encode(BsonWriter writer, OperationType value, EncoderContext encoderContext) {
        writer.writeString(value.getValue());
    }

    @Override
    public Class<OperationType> getEncoderClass() {
        return OperationType.class;
    }
}

