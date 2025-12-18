/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandProtocol;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.SessionContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public interface ProtocolExecutor {
    @Nullable
    public <T> T execute(CommandProtocol<T> var1, InternalConnection var2, SessionContext var3);

    public <T> void executeAsync(CommandProtocol<T> var1, InternalConnection var2, SessionContext var3, SingleResultCallback<T> var4);
}

