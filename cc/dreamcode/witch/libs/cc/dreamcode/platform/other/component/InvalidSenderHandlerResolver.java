/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidSenderHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class InvalidSenderHandlerResolver
implements ComponentClassResolver<InvalidSenderHandler> {
    private final CommandProvider commandProvider;

    @Inject
    public InvalidSenderHandlerResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<InvalidSenderHandler> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return InvalidSenderHandler.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-invalid-sender-handler";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull InvalidSenderHandler invalidSenderHandler) {
        if (invalidSenderHandler == null) {
            throw new NullPointerException("invalidSenderHandler is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public InvalidSenderHandler resolve(@NonNull Injector injector, @NonNull Class<InvalidSenderHandler> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        InvalidSenderHandler invalidSenderHandler = injector.createInstance(type);
        this.commandProvider.setInvalidSenderHandler(invalidSenderHandler);
        return invalidSenderHandler;
    }
}

