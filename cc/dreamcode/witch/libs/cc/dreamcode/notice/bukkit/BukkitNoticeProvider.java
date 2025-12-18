/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit;

import cc.dreamcode.witch.libs.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.plugin.Plugin;

public class BukkitNoticeProvider {
    private static BukkitNoticeProvider instance;
    private final Plugin plugin;
    private final BukkitAudiences bukkitAudiences;

    public BukkitNoticeProvider(@NonNull Plugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        instance = this;
        this.plugin = plugin;
        this.bukkitAudiences = BukkitAudiences.create(plugin);
    }

    public static BukkitNoticeProvider create(@NonNull Plugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        return new BukkitNoticeProvider(plugin);
    }

    @Generated
    public static BukkitNoticeProvider getInstance() {
        return instance;
    }

    @Generated
    public Plugin getPlugin() {
        return this.plugin;
    }

    @Generated
    public BukkitAudiences getBukkitAudiences() {
        return this.bukkitAudiences;
    }
}

