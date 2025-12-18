/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.io.Closeable;
import java.util.Iterator;
import java.util.function.Consumer;

@NotThreadSafe
public interface MongoCursor<TResult>
extends Iterator<TResult>,
Closeable {
    @Override
    public void close();

    @Override
    public boolean hasNext();

    @Override
    public TResult next();

    public int available();

    @Nullable
    public TResult tryNext();

    @Nullable
    public ServerCursor getServerCursor();

    public ServerAddress getServerAddress();

    @Override
    default public void forEachRemaining(Consumer<? super TResult> action) {
        try {
            Iterator.super.forEachRemaining(action);
        } finally {
            this.close();
        }
    }
}

