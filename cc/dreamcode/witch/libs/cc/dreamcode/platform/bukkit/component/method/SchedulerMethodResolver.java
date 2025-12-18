/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.method;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.scheduler.Scheduler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentMethodResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;

public class SchedulerMethodResolver
implements ComponentMethodResolver<Scheduler> {
    private final DreamBukkitPlatform dreamBukkitPlatform;

    @Inject
    public SchedulerMethodResolver(DreamBukkitPlatform dreamBukkitPlatform) {
        this.dreamBukkitPlatform = dreamBukkitPlatform;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<Scheduler> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Scheduler.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "scheduler";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull Scheduler scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler is marked non-null but is null");
        }
        return new MapBuilder<String, Boolean>().put("async", Boolean.valueOf(scheduler.async())).put("start-time", (Boolean)((Object)Long.valueOf(scheduler.delay()))).put("interval-time", (Boolean)((Object)Long.valueOf(scheduler.interval()))).build();
    }

    @Override
    public void apply(@NonNull Injector injector, @NonNull Scheduler scheduler, @NonNull Method method, @NonNull Object instance) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (scheduler == null) {
            throw new NullPointerException("scheduler is marked non-null but is null");
        }
        if (method == null) {
            throw new NullPointerException("method is marked non-null but is null");
        }
        if (instance == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        Runnable runnable = () -> {
            try {
                method.invoke(instance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException("Cannot invoke scheduler method", e);
            }
        };
        if (scheduler.async()) {
            this.dreamBukkitPlatform.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this.dreamBukkitPlatform, runnable, scheduler.delay(), scheduler.interval());
        } else {
            this.dreamBukkitPlatform.getServer().getScheduler().runTaskTimer((Plugin)this.dreamBukkitPlatform, runnable, scheduler.delay(), scheduler.interval());
        }
    }
}

