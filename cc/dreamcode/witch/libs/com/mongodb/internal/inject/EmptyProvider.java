/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.inject;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.internal.inject.OptionalProvider;
import java.util.Optional;

@Immutable
public final class EmptyProvider<T>
implements OptionalProvider<T> {
    private static final EmptyProvider<?> INSTANCE = new EmptyProvider();

    private EmptyProvider() {
    }

    @Override
    public Optional<T> optional() {
        return Optional.empty();
    }

    public static <T> EmptyProvider<T> instance() {
        return INSTANCE;
    }
}

