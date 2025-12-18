/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.AsyncBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;

public interface AsyncAggregateResponseBatchCursor<T>
extends AsyncBatchCursor<T> {
    @Nullable
    public BsonDocument getPostBatchResumeToken();

    @Nullable
    public BsonTimestamp getOperationTime();

    public boolean isFirstBatchEmpty();

    public int getMaxWireVersion();
}

