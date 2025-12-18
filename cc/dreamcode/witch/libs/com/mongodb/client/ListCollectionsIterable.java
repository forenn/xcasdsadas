/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

public interface ListCollectionsIterable<TResult>
extends MongoIterable<TResult> {
    public ListCollectionsIterable<TResult> filter(@Nullable Bson var1);

    public ListCollectionsIterable<TResult> maxTime(long var1, TimeUnit var3);

    @Override
    public ListCollectionsIterable<TResult> batchSize(int var1);

    public ListCollectionsIterable<TResult> comment(@Nullable String var1);

    public ListCollectionsIterable<TResult> comment(@Nullable BsonValue var1);
}

