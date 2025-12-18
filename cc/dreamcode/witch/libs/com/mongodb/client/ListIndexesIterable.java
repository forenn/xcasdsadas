/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import java.util.concurrent.TimeUnit;

public interface ListIndexesIterable<TResult>
extends MongoIterable<TResult> {
    public ListIndexesIterable<TResult> maxTime(long var1, TimeUnit var3);

    @Override
    public ListIndexesIterable<TResult> batchSize(int var1);

    public ListIndexesIterable<TResult> comment(@Nullable String var1);

    public ListIndexesIterable<TResult> comment(@Nullable BsonValue var1);
}

