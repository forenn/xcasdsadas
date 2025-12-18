/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.Function;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.ListCollectionNamesIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoCursor;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.internal.ListCollectionsIterableImpl;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

final class ListCollectionNamesIterableImpl
implements ListCollectionNamesIterable {
    private final ListCollectionsIterableImpl<BsonDocument> wrapped;
    private final MongoIterable<String> wrappedWithMapping;

    ListCollectionNamesIterableImpl(ListCollectionsIterableImpl<BsonDocument> wrapped) {
        this.wrapped = wrapped;
        this.wrappedWithMapping = wrapped.map((TResult collectionDoc) -> collectionDoc.getString("name").getValue());
    }

    @Override
    public ListCollectionNamesIterable filter(@Nullable Bson filter) {
        this.wrapped.filter(filter);
        return this;
    }

    @Override
    public ListCollectionNamesIterable maxTime(long maxTime, TimeUnit timeUnit) {
        Assertions.notNull("timeUnit", timeUnit);
        this.wrapped.maxTime(maxTime, timeUnit);
        return this;
    }

    @Override
    public ListCollectionNamesIterable batchSize(int batchSize) {
        this.wrapped.batchSize(batchSize);
        return this;
    }

    @Override
    public ListCollectionNamesIterable comment(@Nullable String comment) {
        this.wrapped.comment(comment);
        return this;
    }

    @Override
    public ListCollectionNamesIterable comment(@Nullable BsonValue comment) {
        this.wrapped.comment(comment);
        return this;
    }

    @Override
    public ListCollectionNamesIterable authorizedCollections(boolean authorizedCollections) {
        this.wrapped.authorizedCollections(authorizedCollections);
        return this;
    }

    @Override
    public MongoCursor<String> iterator() {
        return this.wrappedWithMapping.iterator();
    }

    @Override
    public MongoCursor<String> cursor() {
        return this.wrappedWithMapping.cursor();
    }

    @Override
    @Nullable
    public String first() {
        return this.wrappedWithMapping.first();
    }

    @Override
    public <U> MongoIterable<U> map(Function<String, U> mapper) {
        return this.wrappedWithMapping.map(mapper);
    }

    @Override
    public <A extends Collection<? super String>> A into(A target) {
        return this.wrappedWithMapping.into(target);
    }

    ListCollectionsIterableImpl<BsonDocument> getWrapped() {
        return this.wrapped;
    }
}

