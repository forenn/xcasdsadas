/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitTask
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.bukkit;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import java.time.Duration;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class BukkitExecutor
implements TaskerExecutor<BukkitTask> {
    protected final Plugin plugin;

    @Override
    public boolean isMain() {
        return Bukkit.isPrimaryThread();
    }

    @Override
    public BukkitTask schedule(@NonNull Runnable runnable, boolean async) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (async) {
            return Bukkit.getScheduler().runTaskTimerAsynchronously(this.plugin, runnable, 1L, 1L);
        }
        return Bukkit.getScheduler().runTaskTimer(this.plugin, runnable, 1L, 1L);
    }

    @Override
    public BukkitTask schedule(@NonNull Runnable runnable, @NonNull Duration delay, @NonNull Duration rate, boolean async) {
        long rateTicks;
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (delay == null) {
            throw new NullPointerException("delay is marked non-null but is null");
        }
        if (rate == null) {
            throw new NullPointerException("rate is marked non-null but is null");
        }
        long delayTicks = delay.toMillis() < 50L ? 1L : delay.toMillis() / 50L;
        long l = rateTicks = rate.toMillis() < 50L ? 1L : rate.toMillis() / 50L;
        if (async) {
            return Bukkit.getScheduler().runTaskTimerAsynchronously(this.plugin, runnable, delayTicks, rateTicks);
        }
        return Bukkit.getScheduler().runTaskTimer(this.plugin, runnable, delayTicks, rateTicks);
    }

    @Override
    public BukkitTask run(@NonNull Runnable runnable, boolean async) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (async) {
            return Bukkit.getScheduler().runTaskAsynchronously(this.plugin, runnable);
        }
        return Bukkit.getScheduler().runTask(this.plugin, runnable);
    }

    @Override
    public BukkitTask runLater(@NonNull Runnable runnable, @NonNull Duration delay, boolean async) {
        long delayTicks;
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (delay == null) {
            throw new NullPointerException("delay is marked non-null but is null");
        }
        if (delay.isZero()) {
            return this.run(runnable, async);
        }
        long l = delayTicks = delay.toMillis() < 50L ? 1L : delay.toMillis() / 50L;
        if (async) {
            return Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, runnable, delayTicks);
        }
        return Bukkit.getScheduler().runTaskLater(this.plugin, runnable, delayTicks);
    }

    @Override
    public void cancel(@NonNull BukkitTask task) {
        if (task == null) {
            throw new NullPointerException("task is marked non-null but is null");
        }
        task.cancel();
    }

    public BukkitExecutor(Plugin plugin) {
        this.plugin = plugin;
    }
}

