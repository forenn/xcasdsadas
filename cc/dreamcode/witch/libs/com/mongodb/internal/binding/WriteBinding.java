/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ConnectionSource;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;

public interface WriteBinding
extends BindingContext,
ReferenceCounted {
    public ConnectionSource getWriteConnectionSource();

    @Override
    public WriteBinding retain();
}

