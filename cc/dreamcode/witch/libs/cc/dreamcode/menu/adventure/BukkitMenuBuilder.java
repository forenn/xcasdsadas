/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.DreamMenuBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

public class BukkitMenuBuilder
extends DreamMenuBuilder<BukkitMenu, InventoryType, ItemStack> {
    public BukkitMenuBuilder(@NonNull String name, int rows, Map<Integer, ItemStack> items) {
        super(InventoryType.CHEST, name, rows, items == null ? new HashMap() : items);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }

    public BukkitMenuBuilder(@NonNull InventoryType inventoryType, @NonNull String name, Map<Integer, ItemStack> items) {
        super(inventoryType, name, inventoryType.getDefaultSize(), items == null ? new HashMap() : items);
        if (inventoryType == null) {
            throw new NullPointerException("inventoryType is marked non-null but is null");
        }
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }

    @Override
    public BukkitMenu buildEmpty() {
        if (((InventoryType)this.getInventoryType()).equals((Object)InventoryType.CHEST)) {
            return new BukkitMenu(this.getName(), this.getRows(), 0);
        }
        return new BukkitMenu((InventoryType)this.getInventoryType(), this.getName(), 0);
    }

    @Override
    public BukkitMenu buildEmpty(@NonNull Map<String, Object> replaceMap) {
        if (replaceMap == null) {
            throw new NullPointerException("replaceMap is marked non-null but is null");
        }
        if (((InventoryType)this.getInventoryType()).equals((Object)InventoryType.CHEST)) {
            return new BukkitMenu(this.getName(), replaceMap, this.getRows(), 0);
        }
        return new BukkitMenu((InventoryType)this.getInventoryType(), this.getName(), replaceMap, 0);
    }

    @Override
    public BukkitMenu buildWithItems() {
        BukkitMenu bukkitMenu = this.buildEmpty();
        this.getItems().forEach((slot, item) -> bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack()));
        return bukkitMenu;
    }

    @Override
    public BukkitMenu buildWithItems(@NonNull Map<String, Object> replaceMap) {
        if (replaceMap == null) {
            throw new NullPointerException("replaceMap is marked non-null but is null");
        }
        Object bukkitMenu = this.buildEmpty((Map)replaceMap);
        this.getItems().forEach((arg_0, arg_1) -> BukkitMenuBuilder.lambda$buildWithItems$1((BukkitMenu)bukkitMenu, replaceMap, arg_0, arg_1));
        return bukkitMenu;
    }

    private static /* synthetic */ void lambda$buildWithItems$1(BukkitMenu bukkitMenu, Map replaceMap, Integer slot, ItemStack item) {
        bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors(replaceMap).toItemStack());
    }
}

