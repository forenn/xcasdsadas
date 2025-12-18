/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.scheduler.Scheduler;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;

public class RunnableResolver
implements ComponentClassResolver<Runnable> {
    private final DreamBukkitPlatform dreamBukkitPlatform;

    @Inject
    public RunnableResolver(DreamBukkitPlatform dreamBukkitPlatform) {
        this.dreamBukkitPlatform = dreamBukkitPlatform;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<Runnable> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Runnable.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "task";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        Scheduler scheduler = runnable.getClass().getAnnotation(Scheduler.class);
        if (scheduler == null) {
            throw new PlatformException("Runnable must have @Scheduler annotation.");
        }
        return new MapBuilder<String, Boolean>().put("async", Boolean.valueOf(scheduler.async())).put("start-time", (Boolean)((Object)Long.valueOf(scheduler.delay()))).put("interval-time", (Boolean)((Object)Long.valueOf(scheduler.interval()))).build();
    }

    @Override
    public Runnable resolve(@NonNull Injector injector, @NonNull Class<Runnable> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        Runnable runnable = injector.createInstance(type);
        Scheduler scheduler = runnable.getClass().getAnnotation(Scheduler.class);
        if (scheduler == null) {
            throw new PlatformException("Runnable must have @Scheduler annotation.");
        }
        if (scheduler.async()) {
            this.dreamBukkitPlatform.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this.dreamBukkitPlatform, runnable, scheduler.delay(), scheduler.interval());
        } else {
            this.dreamBukkitPlatform.getServer().getScheduler().runTaskTimer((Plugin)this.dreamBukkitPlatform, runnable, scheduler.delay(), scheduler.interval());
        }
        return runnable;
    }
}

