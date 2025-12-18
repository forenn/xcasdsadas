/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Command;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.Map;
import lombok.NonNull;

public class CommandBaseResolver
implements ComponentClassResolver<CommandBase> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandBaseResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<CommandBase> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return CommandBase.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "command";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull CommandBase commandBase) {
        if (commandBase == null) {
            throw new NullPointerException("commandBase is marked non-null but is null");
        }
        Command command = commandBase.getClass().getAnnotation(Command.class);
        if (command == null) {
            throw new RuntimeException("Cannot find @Command annotation in class " + commandBase.getClass().getSimpleName());
        }
        return new MapBuilder<String, String>().put("name", command.name()).put("aliases", StringUtil.join(command.aliases(), ", ")).build();
    }

    @Override
    public CommandBase resolve(@NonNull Injector injector, @NonNull Class<CommandBase> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        CommandBase commandBase = injector.createInstance(type);
        this.commandProvider.register(commandBase);
        return commandBase;
    }
}

