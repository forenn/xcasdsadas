/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class CommandBindResolver
implements ComponentClassResolver<BindResolver<?>> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandBindResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<BindResolver<?>> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return BindResolver.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-bind-resolver";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull BindResolver<?> bindResolver) {
        if (bindResolver == null) {
            throw new NullPointerException("bindResolver is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public BindResolver<?> resolve(@NonNull Injector injector, @NonNull Class<BindResolver<?>> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        BindResolver<?> bindResolver = injector.createInstance(type);
        this.commandProvider.registerBind(bindResolver);
        return bindResolver;
    }
}

