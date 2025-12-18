/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.inject;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.internal.inject.Provider;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@ThreadSafe
public final class SameObjectProvider<T>
implements Provider<T> {
    private final AtomicReference<T> object = new AtomicReference();

    private SameObjectProvider(@Nullable T o) {
        if (o != null) {
            this.initialize(o);
        }
    }

    @Override
    public T get() {
        return Assertions.assertNotNull(this.object.get());
    }

    @Override
    public Optional<T> optional() {
        return Optional.of(this.get());
    }

    public void initialize(T o) {
        Assertions.assertTrue(this.object.compareAndSet(null, o));
    }

    public static <T> SameObjectProvider<T> initialized(T o) {
        return new SameObjectProvider<T>(o);
    }

    public static <T> SameObjectProvider<T> uninitialized() {
        return new SameObjectProvider<Object>(null);
    }
}

