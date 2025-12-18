/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginManager
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.DreamMenuProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenuPaginated;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.listener.BukkitMenuListener;
import java.util.function.Consumer;
import lombok.NonNull;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public final class BukkitMenuProvider
implements DreamMenuProvider<BukkitMenu, InventoryType, BukkitMenuPaginated> {
    private static BukkitMenuProvider INSTANCE;

    public BukkitMenuProvider(@NonNull Plugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        INSTANCE = this;
        PluginManager pluginManager = plugin.getServer().getPluginManager();
        pluginManager.registerEvents((Listener)new BukkitMenuListener(), plugin);
    }

    public static BukkitMenuProvider create(@NonNull Plugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        return new BukkitMenuProvider(plugin);
    }

    @Override
    public BukkitMenu createDefault(@NonNull String title, int rows) {
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        return new BukkitMenu(title, rows, 0);
    }

    @Override
    public BukkitMenu createDefault(@NonNull String title, int rows, @NonNull Consumer<BukkitMenu> consumer) {
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        BukkitMenu bukkitMenu = new BukkitMenu(title, rows, 0);
        consumer.accept(bukkitMenu);
        return bukkitMenu;
    }

    @Override
    public BukkitMenu createDefault(@NonNull InventoryType type, @NonNull String title) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        return new BukkitMenu(type, title, 0);
    }

    @Override
    public BukkitMenu createDefault(@NonNull InventoryType type, @NonNull String title, @NonNull Consumer<BukkitMenu> consumer) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        BukkitMenu bukkitMenu = new BukkitMenu(type, title, 0);
        consumer.accept(bukkitMenu);
        return bukkitMenu;
    }

    @Override
    public BukkitMenuPaginated createPaginated(@NonNull BukkitMenu bukkitMenu) {
        if (bukkitMenu == null) {
            throw new NullPointerException("bukkitMenu is marked non-null but is null");
        }
        return new BukkitMenuPaginated(bukkitMenu);
    }

    @Override
    public BukkitMenuPaginated createPaginated(@NonNull BukkitMenu bukkitMenu, @NonNull Consumer<BukkitMenu> consumer) {
        if (bukkitMenu == null) {
            throw new NullPointerException("bukkitMenu is marked non-null but is null");
        }
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        consumer.accept(bukkitMenu);
        return new BukkitMenuPaginated(bukkitMenu);
    }

    public static BukkitMenuProvider getInstance() {
        if (INSTANCE == null) {
            throw new RuntimeException("BukkitMenuProvider not found, make sure it is registered");
        }
        return INSTANCE;
    }
}

