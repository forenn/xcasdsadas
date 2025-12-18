/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CommandResultDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonArrayCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonBinaryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonBooleanCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDBPointerCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDateTimeCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDecimal128Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDoubleCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonInt32Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonInt64Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonJavaScriptCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonJavaScriptWithScopeCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonMaxKeyCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonMinKeyCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonNullCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonObjectIdCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonRegularExpressionCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonStringCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonSymbolCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonTimestampCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonUndefinedCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class CommandResultCodecProvider<P>
implements CodecProvider {
    private final Map<Class<?>, Codec<?>> codecs = new HashMap();
    private final Decoder<P> payloadDecoder;
    private final List<String> fieldsContainingPayload;

    CommandResultCodecProvider(Decoder<P> payloadDecoder, List<String> fieldContainingPayload) {
        this.payloadDecoder = payloadDecoder;
        this.fieldsContainingPayload = fieldContainingPayload;
        this.addCodecs();
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        if (this.codecs.containsKey(clazz)) {
            return this.codecs.get(clazz);
        }
        if (clazz == BsonArray.class) {
            return new BsonArrayCodec(registry);
        }
        if (clazz == BsonDocument.class) {
            return new CommandResultDocumentCodec<P>(registry, this.payloadDecoder, this.fieldsContainingPayload);
        }
        return null;
    }

    private void addCodecs() {
        this.addCodec(new BsonNullCodec());
        this.addCodec(new BsonBinaryCodec());
        this.addCodec(new BsonBooleanCodec());
        this.addCodec(new BsonDateTimeCodec());
        this.addCodec(new BsonDBPointerCodec());
        this.addCodec(new BsonDoubleCodec());
        this.addCodec(new BsonInt32Codec());
        this.addCodec(new BsonInt64Codec());
        this.addCodec(new BsonDecimal128Codec());
        this.addCodec(new BsonMinKeyCodec());
        this.addCodec(new BsonMaxKeyCodec());
        this.addCodec(new BsonJavaScriptCodec());
        this.addCodec(new BsonObjectIdCodec());
        this.addCodec(new BsonRegularExpressionCodec());
        this.addCodec(new BsonStringCodec());
        this.addCodec(new BsonSymbolCodec());
        this.addCodec(new BsonTimestampCodec());
        this.addCodec(new BsonUndefinedCodec());
        this.addCodec(new BsonJavaScriptWithScopeCodec(new BsonDocumentCodec()));
    }

    private <T extends BsonValue> void addCodec(Codec<T> codec) {
        this.codecs.put(codec.getEncoderClass(), codec);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        CommandResultCodecProvider that = (CommandResultCodecProvider)o;
        if (!this.fieldsContainingPayload.equals(that.fieldsContainingPayload)) {
            return false;
        }
        return this.payloadDecoder.getClass().equals(that.payloadDecoder.getClass());
    }

    public int hashCode() {
        int result = this.payloadDecoder.getClass().hashCode();
        result = 31 * result + this.fieldsContainingPayload.hashCode();
        return result;
    }
}

