/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginManager
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class ListenerResolver
implements ComponentClassResolver<Listener> {
    private final DreamBukkitPlatform dreamBukkitPlatform;

    @Inject
    public ListenerResolver(DreamBukkitPlatform dreamBukkitPlatform) {
        this.dreamBukkitPlatform = dreamBukkitPlatform;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<Listener> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Listener.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "listener (events)";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull Listener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is marked non-null but is null");
        }
        return new MapBuilder<String, String>().put("handlers", Arrays.stream(listener.getClass().getDeclaredMethods()).filter(method -> method.getAnnotation(EventHandler.class) != null).map(Method::getName).collect(Collectors.joining(", "))).build();
    }

    @Override
    public Listener resolve(@NonNull Injector injector, @NonNull Class<Listener> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        Listener listener = injector.createInstance(type);
        PluginManager pluginManager = this.dreamBukkitPlatform.getServer().getPluginManager();
        pluginManager.registerEvents(listener, (Plugin)this.dreamBukkitPlatform);
        return listener;
    }
}

