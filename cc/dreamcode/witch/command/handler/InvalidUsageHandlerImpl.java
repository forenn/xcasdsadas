/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.command.handler;

import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandPathMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidUsageHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.List;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;

public class InvalidUsageHandlerImpl
implements InvalidUsageHandler {
    private final MessageConfig messageConfig;

    @Override
    public void handle(@NonNull DreamSender<?> dreamSender, @NonNull Optional<CommandMeta> optionalCommandMeta, @NonNull CommandInput commandInput) {
        if (dreamSender == null) {
            throw new NullPointerException("dreamSender is marked non-null but is null");
        }
        if (optionalCommandMeta == null) {
            throw new NullPointerException("optionalCommandMeta is marked non-null but is null");
        }
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        BukkitSender bukkitSender = (BukkitSender)dreamSender;
        if (!optionalCommandMeta.isPresent()) {
            this.messageConfig.usageNotFound.send(bukkitSender.getHandler());
            return;
        }
        CommandMeta commandMeta = optionalCommandMeta.get();
        List<CommandPathMeta> commandPathMetas = commandMeta.getFilteredCommandPaths(dreamSender);
        if (commandPathMetas.isEmpty()) {
            this.messageConfig.pathNotFound.send(bukkitSender.getHandler(), new MapBuilder<String, String>().put("label", "/" + commandMeta.getCommandContext().getName()).put("description", commandMeta.getCommandContext().getDescription()).build());
            return;
        }
        this.messageConfig.usage.send(bukkitSender.getHandler(), new MapBuilder<String, String>().put("label", "/" + commandMeta.getCommandContext().getName()).put("description", commandMeta.getCommandContext().getDescription()).build());
        for (CommandPathMeta commandPathMeta : commandPathMetas) {
            this.messageConfig.usagePath.send(bukkitSender.getHandler(), new MapBuilder<String, String>().put("usage", commandPathMeta.getUsage()).put("description", commandPathMeta.getDescription()).build());
        }
    }

    @Inject
    @Generated
    public InvalidUsageHandlerImpl(MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }
}

