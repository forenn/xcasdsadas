/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.method;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandPathMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentMethodResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.annotation.SingleCommand;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import lombok.NonNull;

public class CommandMethodResolver
implements ComponentMethodResolver<SingleCommand> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandMethodResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<SingleCommand> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return SingleCommand.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "command";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull SingleCommand singleCommand) {
        if (singleCommand == null) {
            throw new NullPointerException("singleCommand is marked non-null but is null");
        }
        return new MapBuilder<String, String>().put("name", singleCommand.name()).put("aliases", StringUtil.join(singleCommand.aliases(), ", ")).build();
    }

    @Override
    public void apply(@NonNull Injector injector, @NonNull SingleCommand singleCommand, final @NonNull Method method, @NonNull Object instance) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (singleCommand == null) {
            throw new NullPointerException("singleCommand is marked non-null but is null");
        }
        if (method == null) {
            throw new NullPointerException("method is marked non-null but is null");
        }
        if (instance == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        CommandBase commandBase = new CommandBase(){

            @Override
            public List<CommandPathMeta> getCommandPaths(@NonNull CommandMeta commandMeta) {
                if (commandMeta == null) {
                    throw new NullPointerException("commandMeta is marked non-null but is null");
                }
                method.setAccessible(true);
                Executor executor = method.getAnnotation(Executor.class);
                if (executor == null) {
                    throw new RuntimeException("Executor annotation not found");
                }
                return ListBuilder.of(new CommandPathMeta(commandMeta, method, executor));
            }
        };
        CommandContext commandContext = new CommandContext(singleCommand.name(), singleCommand.aliases(), singleCommand.description());
        this.commandProvider.register(commandContext, commandBase, instance);
    }
}

