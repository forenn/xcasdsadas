/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.AsyncConnectionSource;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;

public interface AsyncReadBinding
extends BindingContext,
ReferenceCounted {
    public ReadPreference getReadPreference();

    public void getReadConnectionSource(SingleResultCallback<AsyncConnectionSource> var1);

    public void getReadConnectionSource(int var1, ReadPreference var2, SingleResultCallback<AsyncConnectionSource> var3);

    @Override
    public AsyncReadBinding retain();
}

