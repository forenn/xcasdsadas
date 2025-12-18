/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidPermissionHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class InvalidPermissionHandlerResolver
implements ComponentClassResolver<InvalidPermissionHandler> {
    private final CommandProvider commandProvider;

    @Inject
    public InvalidPermissionHandlerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<InvalidPermissionHandler> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return InvalidPermissionHandler.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-invalid-permission-handler";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull InvalidPermissionHandler invalidPermissionHandler) {
        if (invalidPermissionHandler == null) {
            throw new NullPointerException("invalidPermissionHandler is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public InvalidPermissionHandler resolve(@NonNull Injector injector, @NonNull Class<InvalidPermissionHandler> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        InvalidPermissionHandler invalidPermissionHandler = injector.createInstance(type);
        this.commandProvider.setInvalidPermissionHandler(invalidPermissionHandler);
        return invalidPermissionHandler;
    }
}

