/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AsyncConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Connection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ProtocolExecutor;

interface ConnectionFactory {
    public Connection create(InternalConnection var1, ProtocolExecutor var2, ClusterConnectionMode var3);

    public AsyncConnection createAsync(InternalConnection var1, ProtocolExecutor var2, ClusterConnectionMode var3);
}

