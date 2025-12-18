/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandScheduler;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;

public class BukkitCommandScheduler
implements CommandScheduler {
    private final Plugin plugin;

    @Override
    public void async(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.plugin.getServer().getScheduler().runTaskAsynchronously(this.plugin, runnable);
    }

    @Generated
    public BukkitCommandScheduler(Plugin plugin) {
        this.plugin = plugin;
    }
}

