/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.AbstractWriteSearchIndexOperation;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.SearchIndexRequest;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonString;

final class UpdateSearchIndexesOperation
extends AbstractWriteSearchIndexOperation {
    private static final String COMMAND_NAME = "updateSearchIndex";
    private final SearchIndexRequest request;

    UpdateSearchIndexesOperation(MongoNamespace namespace, SearchIndexRequest request) {
        super(namespace);
        this.request = request;
    }

    @Override
    BsonDocument buildCommand() {
        return new BsonDocument(COMMAND_NAME, new BsonString(this.getNamespace().getCollectionName())).append("name", new BsonString(this.request.getIndexName())).append("definition", this.request.getDefinition());
    }
}

