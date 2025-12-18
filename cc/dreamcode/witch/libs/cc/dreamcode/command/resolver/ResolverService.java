/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.ResolverCache;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;

public class ResolverService {
    private final ResolverCache resolverCache;

    public boolean support(@NonNull Class<?> expectingClass, @NonNull String input) {
        if (expectingClass == null) {
            throw new NullPointerException("expectingClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return this.resolve(expectingClass, input).isPresent();
    }

    public boolean supportArray(@NonNull Class<?> expectingClass, @NonNull Object[] input) {
        if (expectingClass == null) {
            throw new NullPointerException("expectingClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return this.resolveArray(expectingClass, input).isPresent();
    }

    public <T> Optional<T> resolve(@NonNull Class<T> expectingClass, @NonNull String input) {
        if (expectingClass == null) {
            throw new NullPointerException("expectingClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        ObjectTransformer<T> objectTransformer = this.resolverCache.get(expectingClass).orElseThrow(() -> new RuntimeException("Cannot find resolver for " + expectingClass));
        return objectTransformer.transform(expectingClass, input);
    }

    public <T> Optional<T[]> resolveArray(@NonNull Class<T> expectingClass, @NonNull Object[] input) {
        if (expectingClass == null) {
            throw new NullPointerException("expectingClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        ArrayTransformer<T> arrayTransformerTransformer = this.resolverCache.getArray(expectingClass).orElseThrow(() -> new RuntimeException("Cannot find array-resolver for " + expectingClass));
        return arrayTransformerTransformer.transform(expectingClass, input);
    }

    @Generated
    public ResolverCache getResolverCache() {
        return this.resolverCache;
    }

    @Generated
    public ResolverService(ResolverCache resolverCache) {
        this.resolverCache = resolverCache;
    }
}

