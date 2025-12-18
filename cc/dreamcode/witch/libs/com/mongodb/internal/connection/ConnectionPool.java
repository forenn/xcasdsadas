/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoConnectionPoolClearedException;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;
import java.io.Closeable;
import java.util.concurrent.TimeUnit;

@ThreadSafe
interface ConnectionPool
extends Closeable {
    public InternalConnection get(OperationContext var1) throws MongoConnectionPoolClearedException;

    public InternalConnection get(OperationContext var1, long var2, TimeUnit var4) throws MongoConnectionPoolClearedException;

    public void getAsync(OperationContext var1, SingleResultCallback<InternalConnection> var2);

    public void invalidate(@Nullable Throwable var1);

    public void invalidate(ObjectId var1, int var2);

    public void ready();

    @Override
    public void close();

    public int getGeneration();
}

