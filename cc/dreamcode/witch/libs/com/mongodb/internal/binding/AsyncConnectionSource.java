/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AsyncConnection;

public interface AsyncConnectionSource
extends BindingContext,
ReferenceCounted {
    public ServerDescription getServerDescription();

    public ReadPreference getReadPreference();

    public void getConnection(SingleResultCallback<AsyncConnection> var1);

    @Override
    public AsyncConnectionSource retain();
}

