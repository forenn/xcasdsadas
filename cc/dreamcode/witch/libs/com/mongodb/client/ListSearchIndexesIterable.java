/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ExplainVerbosity;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Evolving;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.Document;
import java.util.concurrent.TimeUnit;

@Evolving
public interface ListSearchIndexesIterable<TResult>
extends MongoIterable<TResult> {
    public ListSearchIndexesIterable<TResult> name(String var1);

    public ListSearchIndexesIterable<TResult> allowDiskUse(@Nullable Boolean var1);

    @Override
    public ListSearchIndexesIterable<TResult> batchSize(int var1);

    public ListSearchIndexesIterable<TResult> maxTime(long var1, TimeUnit var3);

    public ListSearchIndexesIterable<TResult> collation(@Nullable Collation var1);

    public ListSearchIndexesIterable<TResult> comment(@Nullable String var1);

    public ListSearchIndexesIterable<TResult> comment(@Nullable BsonValue var1);

    public Document explain();

    public Document explain(ExplainVerbosity var1);

    public <E> E explain(Class<E> var1);

    public <E> E explain(Class<E> var1, ExplainVerbosity var2);
}

