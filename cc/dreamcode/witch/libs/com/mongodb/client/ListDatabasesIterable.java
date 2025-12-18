/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

public interface ListDatabasesIterable<TResult>
extends MongoIterable<TResult> {
    public ListDatabasesIterable<TResult> maxTime(long var1, TimeUnit var3);

    @Override
    public ListDatabasesIterable<TResult> batchSize(int var1);

    public ListDatabasesIterable<TResult> filter(@Nullable Bson var1);

    public ListDatabasesIterable<TResult> nameOnly(@Nullable Boolean var1);

    public ListDatabasesIterable<TResult> authorizedDatabasesOnly(@Nullable Boolean var1);

    public ListDatabasesIterable<TResult> comment(@Nullable String var1);

    public ListDatabasesIterable<TResult> comment(@Nullable BsonValue var1);
}

