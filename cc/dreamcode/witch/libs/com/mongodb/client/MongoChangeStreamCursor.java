/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoCursor;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

@NotThreadSafe
public interface MongoChangeStreamCursor<TResult>
extends MongoCursor<TResult> {
    @Nullable
    public BsonDocument getResumeToken();
}

