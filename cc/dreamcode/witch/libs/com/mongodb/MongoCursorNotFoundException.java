/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoQueryException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public class MongoCursorNotFoundException
extends MongoQueryException {
    private static final long serialVersionUID = -4415279469780082174L;
    private final long cursorId;

    public MongoCursorNotFoundException(long cursorId, BsonDocument response, ServerAddress serverAddress) {
        super(response, serverAddress);
        this.cursorId = cursorId;
    }

    public long getCursorId() {
        return this.cursorId;
    }
}

