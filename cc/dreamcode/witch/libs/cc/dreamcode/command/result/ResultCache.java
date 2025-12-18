/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.result;

import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;

public class ResultCache {
    private final List<ResultResolver> resultResolvers = new ArrayList<ResultResolver>();

    public Optional<ResultResolver> get(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.resultResolvers.stream().filter(resultResolver -> resultResolver.isAssignableFrom(type)).findAny();
    }

    public void registerResult(@NonNull ResultResolver resultResolver) {
        if (resultResolver == null) {
            throw new NullPointerException("resultResolver is marked non-null but is null");
        }
        this.resultResolvers.add(resultResolver);
    }

    public void unregisterResult(@NonNull Class<?> resultResolverClass) {
        if (resultResolverClass == null) {
            throw new NullPointerException("resultResolverClass is marked non-null but is null");
        }
        this.resultResolvers.removeIf(resultResolver -> resultResolver.isAssignableFrom(resultResolverClass));
    }
}

