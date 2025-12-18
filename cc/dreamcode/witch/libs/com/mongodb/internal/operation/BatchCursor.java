/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.io.Closeable;
import java.util.Iterator;
import java.util.List;

@NotThreadSafe
public interface BatchCursor<T>
extends Iterator<List<T>>,
Closeable {
    @Override
    public void close();

    @Override
    public boolean hasNext();

    @Override
    public List<T> next();

    public int available();

    public void setBatchSize(int var1);

    public int getBatchSize();

    @Nullable
    public List<T> tryNext();

    @Nullable
    public ServerCursor getServerCursor();

    public ServerAddress getServerAddress();
}

