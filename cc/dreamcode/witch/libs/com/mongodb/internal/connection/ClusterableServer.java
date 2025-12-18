/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Server;
import java.util.Arrays;
import java.util.List;

interface ClusterableServer
extends Server {
    public static final List<Integer> SHUTDOWN_CODES = Arrays.asList(91, 11600);

    public void resetToConnecting();

    public void invalidate();

    public void close();

    public boolean isClosed();

    public void connect();
}

