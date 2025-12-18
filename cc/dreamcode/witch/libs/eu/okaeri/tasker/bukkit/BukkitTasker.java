/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.bukkit;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.bukkit.BukkitExecutor;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.Tasker;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.delayer.Delayer;
import java.time.Duration;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;

public class BukkitTasker
extends Tasker {
    protected BukkitTasker(@NonNull TaskerExecutor<?> executor) {
        super(executor);
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
    }

    public static BukkitTasker newPool(@NonNull Plugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        return new BukkitTasker(new BukkitExecutor(plugin));
    }

    public Delayer newDelayer(@NonNull Duration duration, long checkRateTicks) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return this.newDelayer(duration, Duration.ofMillis(50L * checkRateTicks));
    }
}

