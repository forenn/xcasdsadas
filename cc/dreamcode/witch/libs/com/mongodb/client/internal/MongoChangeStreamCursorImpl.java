/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoChangeStreamCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.AggregateResponseBatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.BatchCursor;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.RawBsonDocument;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import java.util.List;
import java.util.NoSuchElementException;

public class MongoChangeStreamCursorImpl<T>
implements MongoChangeStreamCursor<T> {
    private final AggregateResponseBatchCursor<RawBsonDocument> batchCursor;
    private final Decoder<T> decoder;
    private List<RawBsonDocument> curBatch;
    private int curPos;
    private BsonDocument resumeToken;

    public MongoChangeStreamCursorImpl(BatchCursor<RawBsonDocument> batchCursor, Decoder<T> decoder, @Nullable BsonDocument initialResumeToken) {
        this.batchCursor = (AggregateResponseBatchCursor)batchCursor;
        this.decoder = decoder;
        this.resumeToken = initialResumeToken;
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
        if (this.curBatch == null && this.batchCursor.getPostBatchResumeToken() != null) {
            this.resumeToken = this.batchCursor.getPostBatchResumeToken();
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
        RawBsonDocument nextInBatch = this.curBatch.get(this.curPos);
        this.resumeToken = nextInBatch.getDocument("_id");
        if (this.curPos < this.curBatch.size() - 1) {
            ++this.curPos;
        } else {
            this.curBatch = null;
            this.curPos = 0;
            if (this.batchCursor.getPostBatchResumeToken() != null) {
                this.resumeToken = this.batchCursor.getPostBatchResumeToken();
            }
        }
        return nextInBatch.decode(this.decoder);
    }

    @Override
    @Nullable
    public BsonDocument getResumeToken() {
        return this.resumeToken;
    }
}

