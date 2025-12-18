/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ExplainVerbosity;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.Document;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

public interface AggregateIterable<TResult>
extends MongoIterable<TResult> {
    public void toCollection();

    public AggregateIterable<TResult> allowDiskUse(@Nullable Boolean var1);

    @Override
    public AggregateIterable<TResult> batchSize(int var1);

    public AggregateIterable<TResult> maxTime(long var1, TimeUnit var3);

    public AggregateIterable<TResult> maxAwaitTime(long var1, TimeUnit var3);

    public AggregateIterable<TResult> bypassDocumentValidation(@Nullable Boolean var1);

    public AggregateIterable<TResult> collation(@Nullable Collation var1);

    public AggregateIterable<TResult> comment(@Nullable String var1);

    public AggregateIterable<TResult> comment(@Nullable BsonValue var1);

    public AggregateIterable<TResult> hint(@Nullable Bson var1);

    public AggregateIterable<TResult> hintString(@Nullable String var1);

    public AggregateIterable<TResult> let(@Nullable Bson var1);

    public Document explain();

    public Document explain(ExplainVerbosity var1);

    public <E> E explain(Class<E> var1);

    public <E> E explain(Class<E> var1, ExplainVerbosity var2);
}

