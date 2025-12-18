/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.internal.operation.BatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.MapReduceStatistics;

public interface MapReduceBatchCursor<T>
extends BatchCursor<T> {
    public MapReduceStatistics getStatistics();
}

