/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterSettings;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerDescriptionChangedEvent;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterClock;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerTuple;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.selector.ServerSelector;
import java.io.Closeable;

public interface Cluster
extends Closeable {
    public ClusterSettings getSettings();

    public ClusterId getClusterId();

    @Nullable
    public ClusterableServer getServer(ServerAddress var1);

    public ClusterDescription getCurrentDescription();

    public ClusterClock getClock();

    public ServerTuple selectServer(ServerSelector var1, OperationContext var2);

    public void selectServerAsync(ServerSelector var1, OperationContext var2, SingleResultCallback<ServerTuple> var3);

    @Override
    public void close();

    public boolean isClosed();

    public void withLock(Runnable var1);

    public void onChange(ServerDescriptionChangedEvent var1);
}

