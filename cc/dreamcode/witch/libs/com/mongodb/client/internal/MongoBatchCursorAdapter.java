/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.BatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.List;
import java.util.NoSuchElementException;

public class MongoBatchCursorAdapter<T>
implements MongoCursor<T> {
    private final BatchCursor<T> batchCursor;
    private List<T> curBatch;
    private int curPos;

    public MongoBatchCursorAdapter(BatchCursor<T> batchCursor) {
        this.batchCursor = batchCursor;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Cursors do not support removal");
    }

    @Override
    public void close() {
        this.batchCursor.close();
    }

    @Override
    public boolean hasNext() {
        return this.curBatch != null || this.batchCursor.hasNext();
    }

    @Override
    public T next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.curBatch == null) {
            this.curBatch = this.batchCursor.next();
        }
        return this.getNextInBatch();
    }

    @Override
    public int available() {
        int available = this.batchCursor.available();
        if (this.curBatch != null) {
            available += this.curBatch.size() - this.curPos;
        }
        return available;
    }

    @Override
    @Nullable
    public T tryNext() {
        if (this.curBatch == null) {
            this.curBatch = this.batchCursor.tryNext();
        }
        return this.curBatch == null ? null : (T)this.getNextInBatch();
    }

    @Override
    @Nullable
    public ServerCursor getServerCursor() {
        return this.batchCursor.getServerCursor();
    }

    @Override
    public ServerAddress getServerAddress() {
        return this.batchCursor.getServerAddress();
    }

    private T getNextInBatch() {
        T nextInBatch = this.curBatch.get(this.curPos);
        if (this.curPos < this.curBatch.size() - 1) {
            ++this.curPos;
        } else {
            this.curBatch = null;
            this.curPos = 0;
        }
        return nextInBatch;
    }
}

