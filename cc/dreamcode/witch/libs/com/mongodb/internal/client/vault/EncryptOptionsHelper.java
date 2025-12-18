/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  cc.dreamcode.witch.libs.com.mongodb.crypt.capi.MongoExplicitEncryptOptions
 *  cc.dreamcode.witch.libs.com.mongodb.crypt.capi.MongoExplicitEncryptOptions$Builder
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.client.vault;

import cc.dreamcode.witch.libs.com.mongodb.client.model.vault.EncryptOptions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.vault.RangeOptions;
import cc.dreamcode.witch.libs.com.mongodb.crypt.capi.MongoExplicitEncryptOptions;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.BsonValue;

public final class EncryptOptionsHelper {
    public static MongoExplicitEncryptOptions asMongoExplicitEncryptOptions(EncryptOptions options) {
        RangeOptions rangeOptions;
        MongoExplicitEncryptOptions.Builder encryptOptionsBuilder = MongoExplicitEncryptOptions.builder().algorithm(options.getAlgorithm());
        if (options.getKeyId() != null) {
            encryptOptionsBuilder.keyId(options.getKeyId());
        }
        if (options.getKeyAltName() != null) {
            encryptOptionsBuilder.keyAltName(options.getKeyAltName());
        }
        if (options.getContentionFactor() != null) {
            encryptOptionsBuilder.contentionFactor(options.getContentionFactor());
        }
        if (options.getQueryType() != null) {
            encryptOptionsBuilder.queryType(options.getQueryType());
        }
        if ((rangeOptions = options.getRangeOptions()) != null) {
            Integer precision;
            Long sparsity;
            BsonValue max;
            BsonDocument rangeOptionsBsonDocument = new BsonDocument();
            BsonValue min = rangeOptions.getMin();
            if (min != null) {
                rangeOptionsBsonDocument.put("min", min);
            }
            if ((max = rangeOptions.getMax()) != null) {
                rangeOptionsBsonDocument.put("max", max);
            }
            if ((sparsity = rangeOptions.getSparsity()) != null) {
                rangeOptionsBsonDocument.put("sparsity", new BsonInt64(sparsity));
            }
            if ((precision = rangeOptions.getPrecision()) != null) {
                rangeOptionsBsonDocument.put("precision", new BsonInt32(precision));
            }
            encryptOptionsBuilder.rangeOptions(rangeOptionsBsonDocument);
        }
        return encryptOptionsBuilder.build();
    }

    private EncryptOptionsHelper() {
    }
}

