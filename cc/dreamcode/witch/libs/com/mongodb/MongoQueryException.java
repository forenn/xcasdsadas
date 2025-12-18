/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoCommandException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public class MongoQueryException
extends MongoCommandException {
    private static final long serialVersionUID = -5113350133297015801L;

    public MongoQueryException(BsonDocument response, ServerAddress serverAddress) {
        super(response, serverAddress);
    }
}

