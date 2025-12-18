/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.BsonBoolean;
import cc.dreamcode.witch.libs.org.bson.BsonDateTime;
import cc.dreamcode.witch.libs.org.bson.BsonDbPointer;
import cc.dreamcode.witch.libs.org.bson.BsonDecimal128;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonDocumentWrapper;
import cc.dreamcode.witch.libs.org.bson.BsonDouble;
import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.BsonJavaScript;
import cc.dreamcode.witch.libs.org.bson.BsonJavaScriptWithScope;
import cc.dreamcode.witch.libs.org.bson.BsonMaxKey;
import cc.dreamcode.witch.libs.org.bson.BsonMinKey;
import cc.dreamcode.witch.libs.org.bson.BsonNull;
import cc.dreamcode.witch.libs.org.bson.BsonObjectId;
import cc.dreamcode.witch.libs.org.bson.BsonRegularExpression;
import cc.dreamcode.witch.libs.org.bson.BsonString;
import cc.dreamcode.witch.libs.org.bson.BsonSymbol;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonUndefined;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.RawBsonDocument;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonArrayCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonBinaryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonBooleanCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDBPointerCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDateTimeCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDecimal128Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentWrapperCodec;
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
import cc.dreamcode.witch.libs.org.bson.codecs.BsonTypeClassMap;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonUndefinedCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonValueCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.RawBsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.util.HashMap;
import java.util.Map;

public class BsonValueCodecProvider
implements CodecProvider {
    private static final BsonTypeClassMap DEFAULT_BSON_TYPE_CLASS_MAP;
    private final Map<Class<?>, Codec<?>> codecs = new HashMap();

    public BsonValueCodecProvider() {
        this.addCodecs();
    }

    public static Class<? extends BsonValue> getClassForBsonType(BsonType bsonType) {
        return DEFAULT_BSON_TYPE_CLASS_MAP.get(bsonType);
    }

    public static BsonTypeClassMap getBsonTypeClassMap() {
        return DEFAULT_BSON_TYPE_CLASS_MAP;
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        if (this.codecs.containsKey(clazz)) {
            return this.codecs.get(clazz);
        }
        if (clazz == BsonJavaScriptWithScope.class) {
            return new BsonJavaScriptWithScopeCodec(registry.get(BsonDocument.class));
        }
        if (clazz == BsonValue.class) {
            return new BsonValueCodec(registry);
        }
        if (clazz == BsonDocumentWrapper.class) {
            return new BsonDocumentWrapperCodec(registry.get(BsonDocument.class));
        }
        if (clazz == RawBsonDocument.class) {
            return new RawBsonDocumentCodec();
        }
        if (BsonDocument.class.isAssignableFrom(clazz)) {
            return new BsonDocumentCodec(registry);
        }
        if (BsonArray.class.isAssignableFrom(clazz)) {
            return new BsonArrayCodec(registry);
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
    }

    private <T extends BsonValue> void addCodec(Codec<T> codec) {
        this.codecs.put(codec.getEncoderClass(), codec);
    }

    public String toString() {
        return "BsonValueCodecProvider{}";
    }

    static {
        HashMap map = new HashMap();
        map.put(BsonType.NULL, BsonNull.class);
        map.put(BsonType.ARRAY, BsonArray.class);
        map.put(BsonType.BINARY, BsonBinary.class);
        map.put(BsonType.BOOLEAN, BsonBoolean.class);
        map.put(BsonType.DATE_TIME, BsonDateTime.class);
        map.put(BsonType.DB_POINTER, BsonDbPointer.class);
        map.put(BsonType.DOCUMENT, BsonDocument.class);
        map.put(BsonType.DOUBLE, BsonDouble.class);
        map.put(BsonType.INT32, BsonInt32.class);
        map.put(BsonType.INT64, BsonInt64.class);
        map.put(BsonType.DECIMAL128, BsonDecimal128.class);
        map.put(BsonType.MAX_KEY, BsonMaxKey.class);
        map.put(BsonType.MIN_KEY, BsonMinKey.class);
        map.put(BsonType.JAVASCRIPT, BsonJavaScript.class);
        map.put(BsonType.JAVASCRIPT_WITH_SCOPE, BsonJavaScriptWithScope.class);
        map.put(BsonType.OBJECT_ID, BsonObjectId.class);
        map.put(BsonType.REGULAR_EXPRESSION, BsonRegularExpression.class);
        map.put(BsonType.STRING, BsonString.class);
        map.put(BsonType.SYMBOL, BsonSymbol.class);
        map.put(BsonType.TIMESTAMP, BsonTimestamp.class);
        map.put(BsonType.UNDEFINED, BsonUndefined.class);
        DEFAULT_BSON_TYPE_CLASS_MAP = new BsonTypeClassMap(map);
    }
}

