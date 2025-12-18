/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ConnectionSource;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;

public interface ReadBinding
extends BindingContext,
ReferenceCounted {
    public ReadPreference getReadPreference();

    public ConnectionSource getReadConnectionSource();

    public ConnectionSource getReadConnectionSource(int var1, ReadPreference var2);

    @Override
    public ReadBinding retain();
}

