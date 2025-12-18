/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.inventory.InventoryInteractEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.listener;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.holder.BukkitMenuHolder;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public final class BukkitMenuListener
implements Listener {
    @EventHandler
    private void onInventoryClick(InventoryClickEvent event) {
        Inventory inventory = event.getInventory();
        if (inventory.getHolder() == null) {
            return;
        }
        InventoryHolder inventoryHolder = inventory.getHolder();
        if (inventoryHolder instanceof BukkitMenuHolder) {
            BukkitMenuHolder bukkitMenuHolder = (BukkitMenuHolder)inventoryHolder;
            bukkitMenuHolder.handleClick((InventoryInteractEvent)event);
        }
    }

    @EventHandler
    private void onInventoryInteract(InventoryInteractEvent event) {
        Inventory inventory = event.getInventory();
        if (inventory.getHolder() == null) {
            return;
        }
        InventoryHolder inventoryHolder = inventory.getHolder();
        if (inventoryHolder instanceof BukkitMenuHolder) {
            BukkitMenuHolder bukkitMenuHolder = (BukkitMenuHolder)inventoryHolder;
            bukkitMenuHolder.handleClick(event);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        Inventory inventory = event.getInventory();
        if (inventory.getHolder() == null) {
            return;
        }
        InventoryHolder inventoryHolder = inventory.getHolder();
        if (inventoryHolder instanceof BukkitMenuHolder) {
            BukkitMenuHolder bukkitMenuHolder = (BukkitMenuHolder)inventoryHolder;
            bukkitMenuHolder.handleClose(event);
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        Inventory inventory = event.getInventory();
        if (inventory.getHolder() == null) {
            return;
        }
        InventoryHolder inventoryHolder = inventory.getHolder();
        if (inventoryHolder instanceof BukkitMenuHolder) {
            BukkitMenuHolder bukkitMenuHolder = (BukkitMenuHolder)inventoryHolder;
            bukkitMenuHolder.handleDrag(event);
        }
    }
}

