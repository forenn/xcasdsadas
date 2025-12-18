/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

public interface ListCollectionNamesIterable
extends MongoIterable<String> {
    public ListCollectionNamesIterable filter(@Nullable Bson var1);

    public ListCollectionNamesIterable maxTime(long var1, TimeUnit var3);

    public ListCollectionNamesIterable batchSize(int var1);

    public ListCollectionNamesIterable comment(@Nullable String var1);

    public ListCollectionNamesIterable comment(@Nullable BsonValue var1);

    public ListCollectionNamesIterable authorizedCollections(boolean var1);
}

