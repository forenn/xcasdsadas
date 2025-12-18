/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.AsyncSingleBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.MapReduceAsyncBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.MapReduceStatistics;
import java.util.List;

class MapReduceInlineResultsAsyncCursor<T>
implements MapReduceAsyncBatchCursor<T> {
    private final AsyncSingleBatchCursor<T> delegate;
    private final MapReduceStatistics statistics;

    MapReduceInlineResultsAsyncCursor(AsyncSingleBatchCursor<T> delegate, MapReduceStatistics statistics) {
        this.delegate = delegate;
        this.statistics = statistics;
    }

    @Override
    public MapReduceStatistics getStatistics() {
        return this.statistics;
    }

    @Override
    public void next(SingleResultCallback<List<T>> callback) {
        this.delegate.next(callback);
    }

    @Override
    public void setBatchSize(int batchSize) {
        this.delegate.setBatchSize(batchSize);
    }

    @Override
    public int getBatchSize() {
        return this.delegate.getBatchSize();
    }

    @Override
    public boolean isClosed() {
        return this.delegate.isClosed();
    }

    @Override
    public void close() {
        this.delegate.close();
    }
}

