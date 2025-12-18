/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindCache;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;

public class BindService {
    private final BindCache bindCache;

    public Optional<?> resolveBind(@NonNull Class<?> bindClass, @NonNull DreamSender<?> sender) {
        if (bindClass == null) {
            throw new NullPointerException("bindClass is marked non-null but is null");
        }
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        Optional<BindResolver<?>> optionalBindResolver = this.bindCache.get(bindClass);
        if (!optionalBindResolver.isPresent()) {
            return Optional.empty();
        }
        BindResolver<?> bindResolver = optionalBindResolver.get();
        return Optional.of(bindResolver.resolveBind(sender));
    }

    @Generated
    public BindService(BindCache bindCache) {
        this.bindCache = bindCache;
    }
}

