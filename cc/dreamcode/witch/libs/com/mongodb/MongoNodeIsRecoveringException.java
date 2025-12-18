/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoCommandException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public class MongoNodeIsRecoveringException
extends MongoCommandException {
    private static final long serialVersionUID = 6062524147327071635L;

    public MongoNodeIsRecoveringException(BsonDocument response, ServerAddress serverAddress) {
        super(response, serverAddress);
    }
}

