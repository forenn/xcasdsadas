/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.inject;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.inject.OptionalProvider;
import java.util.Optional;
import java.util.function.Supplier;

@ThreadSafe
public interface Provider<T>
extends OptionalProvider<T>,
Supplier<T> {
    @Override
    public T get();

    @Override
    public Optional<T> optional();
}

