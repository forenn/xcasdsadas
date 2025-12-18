/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.vault;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public final class RewrapManyDataKeyOptions {
    private String provider;
    private BsonDocument masterKey;

    public RewrapManyDataKeyOptions provider(String provider) {
        this.provider = provider;
        return this;
    }

    @Nullable
    public String getProvider() {
        return this.provider;
    }

    public RewrapManyDataKeyOptions masterKey(BsonDocument masterKey) {
        this.masterKey = masterKey;
        return this;
    }

    @Nullable
    public BsonDocument getMasterKey() {
        return this.masterKey;
    }
}

