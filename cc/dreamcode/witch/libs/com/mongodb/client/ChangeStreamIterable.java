/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoChangeStreamCursor;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.ChangeStreamDocument;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.FullDocument;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.FullDocumentBeforeChange;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import java.util.concurrent.TimeUnit;

public interface ChangeStreamIterable<TResult>
extends MongoIterable<ChangeStreamDocument<TResult>> {
    @Override
    public MongoChangeStreamCursor<ChangeStreamDocument<TResult>> cursor();

    public ChangeStreamIterable<TResult> fullDocument(FullDocument var1);

    public ChangeStreamIterable<TResult> fullDocumentBeforeChange(FullDocumentBeforeChange var1);

    public ChangeStreamIterable<TResult> resumeAfter(BsonDocument var1);

    @Override
    public ChangeStreamIterable<TResult> batchSize(int var1);

    public ChangeStreamIterable<TResult> maxAwaitTime(long var1, TimeUnit var3);

    public ChangeStreamIterable<TResult> collation(@Nullable Collation var1);

    public <TDocument> MongoIterable<TDocument> withDocumentClass(Class<TDocument> var1);

    public ChangeStreamIterable<TResult> startAtOperationTime(BsonTimestamp var1);

    public ChangeStreamIterable<TResult> startAfter(BsonDocument var1);

    public ChangeStreamIterable<TResult> comment(@Nullable String var1);

    public ChangeStreamIterable<TResult> comment(@Nullable BsonValue var1);

    public ChangeStreamIterable<TResult> showExpandedEvents(boolean var1);
}

