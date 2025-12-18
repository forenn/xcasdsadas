/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import java.io.Closeable;
import java.util.List;

public interface AsyncBatchCursor<T>
extends Closeable {
    public void next(SingleResultCallback<List<T>> var1);

    public void setBatchSize(int var1);

    public int getBatchSize();

    public boolean isClosed();

    @Override
    public void close();
}

