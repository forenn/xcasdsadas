/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReadBinding;

public interface ReadOperation<T> {
    public T execute(ReadBinding var1);
}

