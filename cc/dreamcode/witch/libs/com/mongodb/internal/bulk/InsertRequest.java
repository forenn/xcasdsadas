/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.bulk;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.internal.bulk.WriteRequest;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public final class InsertRequest
extends WriteRequest {
    private final BsonDocument document;

    public InsertRequest(BsonDocument document) {
        this.document = Assertions.notNull("document", document);
    }

    public BsonDocument getDocument() {
        return this.document;
    }

    @Override
    public WriteRequest.Type getType() {
        return WriteRequest.Type.INSERT;
    }
}

