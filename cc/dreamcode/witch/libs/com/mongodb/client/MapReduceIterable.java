/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.client.model.MapReduceAction;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

@Deprecated
public interface MapReduceIterable<TResult>
extends MongoIterable<TResult> {
    public void toCollection();

    public MapReduceIterable<TResult> collectionName(String var1);

    public MapReduceIterable<TResult> finalizeFunction(@Nullable String var1);

    public MapReduceIterable<TResult> scope(@Nullable Bson var1);

    public MapReduceIterable<TResult> sort(@Nullable Bson var1);

    public MapReduceIterable<TResult> filter(@Nullable Bson var1);

    public MapReduceIterable<TResult> limit(int var1);

    public MapReduceIterable<TResult> jsMode(boolean var1);

    public MapReduceIterable<TResult> verbose(boolean var1);

    public MapReduceIterable<TResult> maxTime(long var1, TimeUnit var3);

    public MapReduceIterable<TResult> action(MapReduceAction var1);

    public MapReduceIterable<TResult> databaseName(@Nullable String var1);

    @Override
    public MapReduceIterable<TResult> batchSize(int var1);

    public MapReduceIterable<TResult> bypassDocumentValidation(@Nullable Boolean var1);

    public MapReduceIterable<TResult> collation(@Nullable Collation var1);
}

