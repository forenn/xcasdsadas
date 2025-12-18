/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.inventory.InventoryInteractEvent
 *  org.bukkit.inventory.InventoryHolder
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.holder;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.holder.DreamMenuHolder;
import java.util.Map;
import java.util.function.Consumer;
import lombok.NonNull;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.inventory.InventoryHolder;

public interface BukkitMenuHolder
extends DreamMenuHolder<HumanEntity>,
InventoryHolder {
    public Map<Integer, Consumer<InventoryClickEvent>> getSlotActions();

    public void setActionOnSlot(int var1, @NonNull Consumer<InventoryClickEvent> var2);

    public void removeActionOnSlot(int var1);

    public void handleClick(@NonNull InventoryInteractEvent var1);

    public void handleClose(@NonNull InventoryCloseEvent var1);

    public void handleDrag(@NonNull InventoryDragEvent var1);
}

