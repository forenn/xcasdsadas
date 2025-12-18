/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonJavaScript;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public class BsonJavaScriptCodec
implements Codec<BsonJavaScript> {
    @Override
    public BsonJavaScript decode(BsonReader reader, DecoderContext decoderContext) {
        return new BsonJavaScript(reader.readJavaScript());
    }

    @Override
    public void encode(BsonWriter writer, BsonJavaScript value, EncoderContext encoderContext) {
        writer.writeJavaScript(value.getCode());
    }

    @Override
    public Class<BsonJavaScript> getEncoderClass() {
        return BsonJavaScript.class;
    }
}

