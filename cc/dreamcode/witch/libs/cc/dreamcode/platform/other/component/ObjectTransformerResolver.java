/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class ObjectTransformerResolver
implements ComponentClassResolver<ObjectTransformer<?>> {
    private final CommandProvider commandProvider;

    @Inject
    public ObjectTransformerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<ObjectTransformer<?>> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ObjectTransformer.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-object-transformer";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull ObjectTransformer<?> objectTransformer) {
        if (objectTransformer == null) {
            throw new NullPointerException("objectTransformer is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public ObjectTransformer<?> resolve(@NonNull Injector injector, @NonNull Class<ObjectTransformer<?>> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        ObjectTransformer<?> objectTransformer = injector.createInstance(type);
        this.commandProvider.registerTransformer(objectTransformer);
        return objectTransformer;
    }
}

