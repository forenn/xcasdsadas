/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.PluginIdentifiableCommand
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitCommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import java.util.Arrays;
import java.util.List;
import lombok.NonNull;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.plugin.Plugin;

public class BukkitCommandWrapper
extends Command
implements PluginIdentifiableCommand {
    private final Plugin plugin;
    private final CommandContext commandContext;
    private final BukkitCommandProvider bukkitCommandProvider;

    public BukkitCommandWrapper(@NonNull Plugin plugin, @NonNull CommandContext context, @NonNull BukkitCommandProvider bukkitCommandProvider) {
        super(context.getName());
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        if (bukkitCommandProvider == null) {
            throw new NullPointerException("bukkitCommandProvider is marked non-null but is null");
        }
        this.plugin = plugin;
        this.commandContext = context;
        this.bukkitCommandProvider = bukkitCommandProvider;
        this.setDescription(context.getDescription());
        this.setAliases(Arrays.asList(context.getAliases()));
    }

    public Plugin getPlugin() {
        return this.plugin;
    }

    public boolean execute(CommandSender sender, String commandLabel, String[] args) {
        BukkitSender bukkitSender = new BukkitSender(sender);
        CommandInput commandInput = new CommandInput(this.commandContext.getName(), args, false);
        this.bukkitCommandProvider.call(bukkitSender, commandInput);
        return true;
    }

    public List<String> tabComplete(CommandSender sender, String alias, String[] args) throws IllegalArgumentException {
        BukkitSender bukkitSender = new BukkitSender(sender);
        CommandInput commandInput = new CommandInput(this.commandContext.getName(), args, false);
        return this.bukkitCommandProvider.getSuggestion(bukkitSender, commandInput);
    }
}

