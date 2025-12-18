/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class ArrayTransformerResolver
implements ComponentClassResolver<ArrayTransformer<?>> {
    private final CommandProvider commandProvider;

    @Inject
    public ArrayTransformerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<ArrayTransformer<?>> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ArrayTransformer.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-array-transformer";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull ArrayTransformer<?> arrayTransformer) {
        if (arrayTransformer == null) {
            throw new NullPointerException("arrayTransformer is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public ArrayTransformer<?> resolve(@NonNull Injector injector, @NonNull Class<ArrayTransformer<?>> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        ArrayTransformer<?> arrayTransformer = injector.createInstance(type);
        this.commandProvider.registerTransformer(arrayTransformer);
        return arrayTransformer;
    }
}

