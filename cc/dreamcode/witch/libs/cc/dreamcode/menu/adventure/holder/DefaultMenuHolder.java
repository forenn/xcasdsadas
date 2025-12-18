/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.inventory.InventoryInteractEvent
 *  org.bukkit.inventory.Inventory
 *  org.jetbrains.annotations.NotNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.holder;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.holder.BukkitMenuHolder;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

public final class DefaultMenuHolder
implements BukkitMenuHolder {
    private final BukkitMenu bukkitMenu;
    private boolean cancelInventoryClick = true;
    private boolean disposeWhenClose = false;
    private Consumer<InventoryClickEvent> inventoryClickEvent;
    private Consumer<InventoryClickEvent> postInventoryClickEvent;
    private Consumer<InventoryCloseEvent> inventoryCloseEvent;
    private Consumer<InventoryDragEvent> inventoryDragEvent;
    private final Map<Integer, Consumer<InventoryClickEvent>> inventoryActions = new HashMap<Integer, Consumer<InventoryClickEvent>>();

    @NotNull
    public Inventory getInventory() {
        return this.bukkitMenu.getInventory();
    }

    @Override
    public void open(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        humanEntity.openInventory(this.bukkitMenu.getInventory());
    }

    @Override
    public Map<Integer, Consumer<InventoryClickEvent>> getSlotActions() {
        return this.inventoryActions;
    }

    @Override
    public void setActionOnSlot(int slot, @NonNull Consumer<InventoryClickEvent> consumer) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        this.inventoryActions.put(slot, consumer);
    }

    @Override
    public void removeActionOnSlot(int slot) {
        this.inventoryActions.remove(slot);
    }

    @Override
    public void handleClick(@NonNull InventoryInteractEvent event) {
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        if (event instanceof InventoryClickEvent) {
            InventoryClickEvent inventoryClickEvent = (InventoryClickEvent)event;
            if (this.inventoryClickEvent != null) {
                this.inventoryClickEvent.accept(inventoryClickEvent);
            }
            this.inventoryActions.getOrDefault(inventoryClickEvent.getRawSlot(), e -> {
                if (this.cancelInventoryClick) {
                    e.setCancelled(true);
                }
            }).accept(inventoryClickEvent);
            if (this.postInventoryClickEvent != null) {
                this.postInventoryClickEvent.accept(inventoryClickEvent);
            }
        }
        if (this.cancelInventoryClick) {
            event.setCancelled(true);
        }
    }

    @Override
    public void handleClose(@NonNull InventoryCloseEvent event) {
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        if (this.inventoryCloseEvent != null) {
            this.inventoryCloseEvent.accept(event);
        }
        if (this.disposeWhenClose) {
            this.dispose();
        }
    }

    @Override
    public void handleDrag(@NonNull InventoryDragEvent event) {
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        if (this.inventoryDragEvent != null) {
            this.inventoryDragEvent.accept(event);
        }
    }

    @Override
    public void dispose() {
        this.getInventory().clear();
        this.inventoryActions.clear();
    }

    @Generated
    public DefaultMenuHolder(BukkitMenu bukkitMenu) {
        this.bukkitMenu = bukkitMenu;
    }

    @Generated
    public boolean isCancelInventoryClick() {
        return this.cancelInventoryClick;
    }

    @Generated
    public void setCancelInventoryClick(boolean cancelInventoryClick) {
        this.cancelInventoryClick = cancelInventoryClick;
    }

    @Generated
    public boolean isDisposeWhenClose() {
        return this.disposeWhenClose;
    }

    @Generated
    public void setDisposeWhenClose(boolean disposeWhenClose) {
        this.disposeWhenClose = disposeWhenClose;
    }

    @Generated
    public Consumer<InventoryClickEvent> getInventoryClickEvent() {
        return this.inventoryClickEvent;
    }

    @Generated
    public void setInventoryClickEvent(Consumer<InventoryClickEvent> inventoryClickEvent) {
        this.inventoryClickEvent = inventoryClickEvent;
    }

    @Generated
    public Consumer<InventoryClickEvent> getPostInventoryClickEvent() {
        return this.postInventoryClickEvent;
    }

    @Generated
    public void setPostInventoryClickEvent(Consumer<InventoryClickEvent> postInventoryClickEvent) {
        this.postInventoryClickEvent = postInventoryClickEvent;
    }

    @Generated
    public Consumer<InventoryCloseEvent> getInventoryCloseEvent() {
        return this.inventoryCloseEvent;
    }

    @Generated
    public void setInventoryCloseEvent(Consumer<InventoryCloseEvent> inventoryCloseEvent) {
        this.inventoryCloseEvent = inventoryCloseEvent;
    }

    @Generated
    public Consumer<InventoryDragEvent> getInventoryDragEvent() {
        return this.inventoryDragEvent;
    }

    @Generated
    public void setInventoryDragEvent(Consumer<InventoryDragEvent> inventoryDragEvent) {
        this.inventoryDragEvent = inventoryDragEvent;
    }
}

