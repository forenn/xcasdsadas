/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoClient;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

class CollectionInfoRetriever {
    private final MongoClient client;

    CollectionInfoRetriever(MongoClient client) {
        this.client = Assertions.notNull("client", client);
    }

    @Nullable
    public BsonDocument filter(String databaseName, BsonDocument filter) {
        return (BsonDocument)this.client.getDatabase(databaseName).listCollections(BsonDocument.class).filter(filter).first();
    }
}

