/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.internal.binding.AsyncReadBinding;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.AsyncWriteBinding;

public interface AsyncReadWriteBinding
extends AsyncReadBinding,
AsyncWriteBinding {
    @Override
    public AsyncReadWriteBinding retain();
}

