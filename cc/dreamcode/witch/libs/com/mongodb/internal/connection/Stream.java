/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.connection.AsyncCompletionHandler;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BufferProvider;
import cc.dreamcode.witch.libs.org.bson.ByteBuf;
import java.io.IOException;
import java.util.List;

public interface Stream
extends BufferProvider {
    public void open() throws IOException;

    public void openAsync(AsyncCompletionHandler<Void> var1);

    public void write(List<ByteBuf> var1) throws IOException;

    public ByteBuf read(int var1) throws IOException;

    public ByteBuf read(int var1, int var2) throws IOException;

    public void writeAsync(List<ByteBuf> var1, AsyncCompletionHandler<Void> var2);

    public void readAsync(int var1, AsyncCompletionHandler<ByteBuf> var2);

    public ServerAddress getAddress();

    public void close();

    public boolean isClosed();
}

