/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.SessionContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public interface CommandProtocol<T> {
    @Nullable
    public T execute(InternalConnection var1);

    public void executeAsync(InternalConnection var1, SingleResultCallback<T> var2);

    public CommandProtocol<T> sessionContext(SessionContext var1);
}

