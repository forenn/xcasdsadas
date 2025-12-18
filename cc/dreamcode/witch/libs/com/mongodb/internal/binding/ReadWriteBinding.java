/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReadBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.WriteBinding;

public interface ReadWriteBinding
extends ReadBinding,
WriteBinding {
    @Override
    public ReadWriteBinding retain();
}

