/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

final class SearchIndexRequest {
    private final BsonDocument definition;
    @Nullable
    private final String indexName;

    SearchIndexRequest(BsonDocument definition, @Nullable String indexName) {
        Assertions.assertNotNull(definition);
        this.definition = definition;
        this.indexName = indexName;
    }

    public BsonDocument getDefinition() {
        return this.definition;
    }

    @Nullable
    public String getIndexName() {
        return this.indexName;
    }
}

