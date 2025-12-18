/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.AsyncConnectionSource;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;

public interface AsyncWriteBinding
extends BindingContext,
ReferenceCounted {
    public void getWriteConnectionSource(SingleResultCallback<AsyncConnectionSource> var1);

    @Override
    public AsyncWriteBinding retain();
}

