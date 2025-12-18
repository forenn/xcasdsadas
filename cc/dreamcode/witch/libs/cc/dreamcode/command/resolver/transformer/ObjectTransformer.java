/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import java.util.Optional;
import lombok.NonNull;

public interface ObjectTransformer<T> {
    public Class<?> getGeneric();

    default public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.getGeneric().isAssignableFrom(type);
    }

    public Optional<T> transform(@NonNull Class<?> var1, @NonNull String var2);
}

