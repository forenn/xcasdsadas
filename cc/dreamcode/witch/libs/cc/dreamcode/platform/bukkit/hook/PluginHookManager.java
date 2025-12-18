/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamLogger;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.PluginHook;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.annotation.Hook;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;
import org.bukkit.Bukkit;

public class PluginHookManager {
    private final DreamPlatform dreamPlatform;
    private final DreamLogger dreamLogger;
    private final List<PluginHook> pluginHooks = new ArrayList<PluginHook>();

    @Inject
    public PluginHookManager(DreamPlatform dreamPlatform, DreamLogger dreamLogger) {
        this.dreamPlatform = dreamPlatform;
        this.dreamLogger = dreamLogger;
    }

    public <T extends PluginHook> Optional<T> get(@NonNull Class<T> pluginHookClass) {
        if (pluginHookClass == null) {
            throw new NullPointerException("pluginHookClass is marked non-null but is null");
        }
        return this.pluginHooks.stream().filter(hook -> hook.getClass().isAssignableFrom(pluginHookClass)).findAny();
    }

    public void registerHook(@NonNull Class<? extends PluginHook> pluginHookClass) {
        if (pluginHookClass == null) {
            throw new NullPointerException("pluginHookClass is marked non-null but is null");
        }
        long time = System.currentTimeMillis();
        if (!pluginHookClass.isAnnotationPresent(Hook.class)) {
            throw new RuntimeException("Hook annotation not found");
        }
        Hook hook = pluginHookClass.getAnnotation(Hook.class);
        if (!Bukkit.getServer().getPluginManager().isPluginEnabled(hook.name())) {
            this.dreamLogger.warning(hook.name() + " not found! Some things may be unavailable.");
            return;
        }
        PluginHook pluginHook = this.dreamPlatform.createInstance(pluginHookClass);
        pluginHook.onInit();
        this.pluginHooks.add(pluginHook);
        this.dreamLogger.info(new DreamLogger.Builder().type("Added hook").name(hook.name()).took(System.currentTimeMillis() - time).build());
    }
}

