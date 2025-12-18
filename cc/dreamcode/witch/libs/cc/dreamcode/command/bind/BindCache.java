/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;

public class BindCache {
    private final List<BindResolver<?>> bindResolvers = new ArrayList();

    public Optional<BindResolver<?>> get(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.bindResolvers.stream().filter(bindResolver -> bindResolver.isAssignableFrom(type)).findAny();
    }

    public void registerBind(@NonNull BindResolver<?> bindResolver) {
        if (bindResolver == null) {
            throw new NullPointerException("bindResolver is marked non-null but is null");
        }
        this.bindResolvers.add(bindResolver);
    }

    public void unregisterBind(@NonNull Class<?> bindClass) {
        if (bindClass == null) {
            throw new NullPointerException("bindClass is marked non-null but is null");
        }
        this.bindResolvers.removeIf(bindResolver -> bindResolver.isAssignableFrom(bindClass));
    }
}

