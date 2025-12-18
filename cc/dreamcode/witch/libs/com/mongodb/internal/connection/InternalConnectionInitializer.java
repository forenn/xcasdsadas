/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnectionInitializationDescription;

interface InternalConnectionInitializer {
    public InternalConnectionInitializationDescription startHandshake(InternalConnection var1);

    public InternalConnectionInitializationDescription finishHandshake(InternalConnection var1, InternalConnectionInitializationDescription var2);

    public void startHandshakeAsync(InternalConnection var1, SingleResultCallback<InternalConnectionInitializationDescription> var2);

    public void finishHandshakeAsync(InternalConnection var1, InternalConnectionInitializationDescription var2, SingleResultCallback<InternalConnectionInitializationDescription> var3);
}

