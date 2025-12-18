/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public class MongoExecutionTimeoutException
extends MongoException {
    private static final long serialVersionUID = 5955669123800274594L;

    public MongoExecutionTimeoutException(int code, String message) {
        super(code, message);
    }

    public MongoExecutionTimeoutException(int code, String message, BsonDocument response) {
        super(code, message, response);
    }
}

