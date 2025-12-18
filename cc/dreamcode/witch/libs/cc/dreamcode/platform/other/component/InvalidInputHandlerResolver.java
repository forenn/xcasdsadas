/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidInputHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class InvalidInputHandlerResolver
implements ComponentClassResolver<InvalidInputHandler> {
    private final CommandProvider commandProvider;

    @Inject
    public InvalidInputHandlerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<InvalidInputHandler> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return InvalidInputHandler.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-invalid-input-handler";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull InvalidInputHandler invalidInputHandler) {
        if (invalidInputHandler == null) {
            throw new NullPointerException("invalidInputHandler is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public InvalidInputHandler resolve(@NonNull Injector injector, @NonNull Class<InvalidInputHandler> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        InvalidInputHandler invalidInputHandler = injector.createInstance(type);
        this.commandProvider.setInvalidInputHandler(invalidInputHandler);
        return invalidInputHandler;
    }
}

