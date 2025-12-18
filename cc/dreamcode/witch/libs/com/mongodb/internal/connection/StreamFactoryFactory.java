/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.SocketSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.SslSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.StreamFactory;

public interface StreamFactoryFactory
extends AutoCloseable {
    public StreamFactory create(SocketSettings var1, SslSettings var2);

    @Override
    public void close();
}

