/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class CommandExtensionResolver
implements ComponentClassResolver<CommandExtension> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandExtensionResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<CommandExtension> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return CommandExtension.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "command-extension";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull CommandExtension commandExtension) {
        if (commandExtension == null) {
            throw new NullPointerException("commandExtension is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public CommandExtension resolve(@NonNull Injector injector, @NonNull Class<CommandExtension> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        CommandExtension commandExtension = injector.createInstance(type);
        this.commandProvider.registerExtension(commandExtension);
        return commandExtension;
    }
}

