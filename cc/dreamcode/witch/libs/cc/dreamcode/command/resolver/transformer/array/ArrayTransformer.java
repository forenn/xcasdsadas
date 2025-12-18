/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array;

import java.util.Optional;
import lombok.NonNull;

public interface ArrayTransformer<T> {
    public Class<?> getGeneric();

    public boolean isAssignableFrom(@NonNull Class<?> var1);

    public Optional<T[]> transform(@NonNull Class<?> var1, @NonNull Object[] var2);
}

