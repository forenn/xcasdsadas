/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.AsyncBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.MapReduceStatistics;

public interface MapReduceAsyncBatchCursor<T>
extends AsyncBatchCursor<T> {
    public MapReduceStatistics getStatistics();
}

