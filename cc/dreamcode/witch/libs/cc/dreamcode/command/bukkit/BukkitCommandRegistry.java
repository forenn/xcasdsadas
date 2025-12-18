/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandMap
 *  org.bukkit.command.SimpleCommandMap
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandRegistry;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitCommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitCommandReflection;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitCommandWrapper;
import lombok.NonNull;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.Plugin;

public class BukkitCommandRegistry
implements CommandRegistry {
    private final Plugin plugin;
    private final BukkitCommandProvider bukkitCommandProvider;
    private final SimpleCommandMap bukkitCommandMap;

    public BukkitCommandRegistry(@NonNull Plugin plugin, @NonNull BukkitCommandProvider bukkitCommandProvider) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (bukkitCommandProvider == null) {
            throw new NullPointerException("bukkitCommandProvider is marked non-null but is null");
        }
        this.plugin = plugin;
        this.bukkitCommandProvider = bukkitCommandProvider;
        SimpleCommandMap simpleCommandMap = BukkitCommandReflection.getSimpleCommandMap(plugin.getServer());
        if (simpleCommandMap == null) {
            throw new RuntimeException("SimpleCommandMap not found");
        }
        this.bukkitCommandMap = simpleCommandMap;
    }

    @Override
    public void register(@NonNull CommandContext commandContext, @NonNull CommandMeta commandMeta) {
        if (commandContext == null) {
            throw new NullPointerException("commandContext is marked non-null but is null");
        }
        if (commandMeta == null) {
            throw new NullPointerException("commandMeta is marked non-null but is null");
        }
        BukkitCommandWrapper bukkitCommandWrapper = new BukkitCommandWrapper(this.plugin, commandContext, this.bukkitCommandProvider);
        this.bukkitCommandMap.register(commandContext.getName(), this.plugin.getName(), (Command)bukkitCommandWrapper);
    }

    @Override
    public void unregister(@NonNull CommandContext commandContext) {
        if (commandContext == null) {
            throw new NullPointerException("commandContext is marked non-null but is null");
        }
        this.bukkitCommandMap.getCommand(commandContext.getName()).unregister((CommandMap)this.bukkitCommandMap);
    }
}

