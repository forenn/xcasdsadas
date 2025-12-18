/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BukkitSender
implements DreamSender<CommandSender> {
    private final CommandSender commandSender;

    @Override
    public DreamSender.Type getType() {
        if (this.commandSender instanceof Player) {
            return DreamSender.Type.CLIENT;
        }
        return DreamSender.Type.CONSOLE;
    }

    @Override
    public String getName() {
        return this.commandSender.getName();
    }

    @Override
    public boolean hasPermission(@NonNull String permission) {
        if (permission == null) {
            throw new NullPointerException("permission is marked non-null but is null");
        }
        return this.commandSender.hasPermission(permission);
    }

    @Override
    public CommandSender getHandler() {
        return this.commandSender;
    }

    @Generated
    public BukkitSender(CommandSender commandSender) {
        this.commandSender = commandSender;
    }
}

