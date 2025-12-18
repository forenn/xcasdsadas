/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.CursorType;
import cc.dreamcode.witch.libs.com.mongodb.ExplainVerbosity;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.Document;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;

public interface FindIterable<TResult>
extends MongoIterable<TResult> {
    public FindIterable<TResult> filter(@Nullable Bson var1);

    public FindIterable<TResult> limit(int var1);

    public FindIterable<TResult> skip(int var1);

    public FindIterable<TResult> maxTime(long var1, TimeUnit var3);

    public FindIterable<TResult> maxAwaitTime(long var1, TimeUnit var3);

    public FindIterable<TResult> projection(@Nullable Bson var1);

    public FindIterable<TResult> sort(@Nullable Bson var1);

    public FindIterable<TResult> noCursorTimeout(boolean var1);

    public FindIterable<TResult> partial(boolean var1);

    public FindIterable<TResult> cursorType(CursorType var1);

    @Override
    public FindIterable<TResult> batchSize(int var1);

    public FindIterable<TResult> collation(@Nullable Collation var1);

    public FindIterable<TResult> comment(@Nullable String var1);

    public FindIterable<TResult> comment(@Nullable BsonValue var1);

    public FindIterable<TResult> hint(@Nullable Bson var1);

    public FindIterable<TResult> hintString(@Nullable String var1);

    public FindIterable<TResult> let(@Nullable Bson var1);

    public FindIterable<TResult> max(@Nullable Bson var1);

    public FindIterable<TResult> min(@Nullable Bson var1);

    public FindIterable<TResult> returnKey(boolean var1);

    public FindIterable<TResult> showRecordId(boolean var1);

    public FindIterable<TResult> allowDiskUse(@Nullable Boolean var1);

    public Document explain();

    public Document explain(ExplainVerbosity var1);

    public <E> E explain(Class<E> var1);

    public <E> E explain(Class<E> var1, ExplainVerbosity var2);
}

