/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.BatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;

@NotThreadSafe
public interface AggregateResponseBatchCursor<T>
extends BatchCursor<T> {
    @Nullable
    public BsonDocument getPostBatchResumeToken();

    @Nullable
    public BsonTimestamp getOperationTime();

    public boolean isFirstBatchEmpty();

    public int getMaxWireVersion();
}

