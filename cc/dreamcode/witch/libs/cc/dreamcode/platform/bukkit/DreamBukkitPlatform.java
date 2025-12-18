/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamLogger;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitLogger;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.ListenerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.RunnableResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.method.SchedulerMethodResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentService;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.OkaeriInjector;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class DreamBukkitPlatform
extends JavaPlugin
implements DreamPlatform {
    private Injector injector;
    private DreamLogger dreamLogger;
    private ComponentService componentService;
    private final AtomicBoolean pluginDisabled = new AtomicBoolean(false);

    public void onLoad() {
        this.injector = OkaeriInjector.create();
        this.injector.registerInjectable(this);
        this.injector.registerInjectable(this.injector);
        this.injector.registerInjectable(this.getServer());
        this.injector.registerInjectable(this.getServer().getScheduler());
        this.injector.registerInjectable(this.getServer().getPluginManager());
        this.dreamLogger = new DreamBukkitLogger(this.getLogger());
        this.injector.registerInjectable(this.dreamLogger);
        this.componentService = new ComponentService(this.injector);
        this.injector.registerInjectable(this.componentService);
        try {
            this.load(this.componentService);
        } catch (Exception e) {
            this.getPluginDisabled().set(true);
            throw new PlatformException("An error was caught when plugin are loading...", e);
        }
    }

    public void onEnable() {
        if (this.getPluginDisabled().get()) {
            return;
        }
        this.componentService.registerResolver(ListenerResolver.class);
        this.componentService.registerResolver(RunnableResolver.class);
        this.componentService.registerMethodResolver(SchedulerMethodResolver.class);
        try {
            this.enable(this.componentService);
        } catch (Exception e) {
            this.getPluginDisabled().set(true);
            throw new PlatformException("An error was caught when plugin are starting...", e);
        }
        this.dreamLogger.info(String.format("Active version: v%s - Author: %s", this.getDescription().getVersion(), this.getDescription().getAuthors()));
    }

    public void onDisable() {
        if (this.getPluginDisabled().get()) {
            return;
        }
        try {
            this.disable();
        } catch (Exception e) {
            throw new PlatformException("An error was caught when plugin are stopping...", e);
        }
        this.dreamLogger.info(String.format("Active version: v%s - Author: %s", this.getDescription().getVersion(), this.getDescription().getAuthors()));
    }

    public abstract void load(@NonNull ComponentService var1);

    @Override
    public <T> T registerInjectable(Class<T> type) {
        T t = this.createInstance(type);
        return this.registerInjectable(t);
    }

    @Override
    public <T> T registerInjectable(@NonNull String name, Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        T t = this.createInstance(type);
        return this.registerInjectable(name, t);
    }

    @Override
    public <T> T registerInjectable(@NonNull T t) {
        if (t == null) {
            throw new NullPointerException("t is marked non-null but is null");
        }
        this.injector.registerInjectable(t);
        if (this.componentService.isDebug()) {
            this.dreamLogger.info(new DreamLogger.Builder().type("Added object instance").name(t.getClass().getSimpleName()).build());
        }
        return t;
    }

    @Override
    public <T> T registerInjectable(@NonNull String name, @NonNull T t) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (t == null) {
            throw new NullPointerException("t is marked non-null but is null");
        }
        this.injector.registerInjectable(name, t);
        if (this.componentService.isDebug()) {
            this.dreamLogger.info(new DreamLogger.Builder().type("Added object instance").name(t.getClass().getSimpleName()).meta("name", name).build());
        }
        return t;
    }

    @Override
    public <T> T createInstance(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.injector.createInstance(type);
    }

    @Override
    public <T> Optional<T> getInject(@NonNull String name, @NonNull Class<T> value) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return this.injector.get(name, value);
    }

    @Override
    public <T> Optional<T> getInject(@NonNull Class<T> value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return this.getInject("", value);
    }

    public void runAsync(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (!this.isEnabled() || this.getPluginDisabled().get()) {
            return;
        }
        this.getServer().getScheduler().runTaskAsynchronously((Plugin)this, runnable);
    }

    @Generated
    public Injector getInjector() {
        return this.injector;
    }

    @Override
    @Generated
    public DreamLogger getDreamLogger() {
        return this.dreamLogger;
    }

    @Override
    @Generated
    public ComponentService getComponentService() {
        return this.componentService;
    }

    @Generated
    public AtomicBoolean getPluginDisabled() {
        return this.pluginDisabled;
    }
}

