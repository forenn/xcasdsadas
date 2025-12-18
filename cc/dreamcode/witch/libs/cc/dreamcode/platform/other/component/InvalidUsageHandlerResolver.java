/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidUsageHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class InvalidUsageHandlerResolver
implements ComponentClassResolver<InvalidUsageHandler> {
    private final CommandProvider commandProvider;

    @Inject
    public InvalidUsageHandlerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<InvalidUsageHandler> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return InvalidUsageHandler.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-invalid-usage-handler";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull InvalidUsageHandler invalidUsageHandler) {
        if (invalidUsageHandler == null) {
            throw new NullPointerException("invalidUsageHandler is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public InvalidUsageHandler resolve(@NonNull Injector injector, @NonNull Class<InvalidUsageHandler> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        InvalidUsageHandler invalidUsageHandler = injector.createInstance(type);
        this.commandProvider.setInvalidUsageHandler(invalidUsageHandler);
        return invalidUsageHandler;
    }
}

