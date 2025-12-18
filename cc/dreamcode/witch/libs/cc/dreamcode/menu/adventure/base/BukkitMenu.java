/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenuPaginated;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.holder.DefaultMenuHolder;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.base.DreamMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.utilities.MenuUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.StringColorUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public final class BukkitMenu
implements DreamMenu<BukkitMenu, BukkitMenuPaginated, ItemStack, InventoryClickEvent, DefaultMenuHolder, HumanEntity> {
    private final InventoryType inventoryType;
    private final String title;
    private final int size;
    private final Map<String, Object> placeholders;
    private final Inventory inventory;
    private final boolean colorizePlaceholders;
    private boolean cancelInventoryClick = true;
    private boolean disposeWhenClose = false;
    private Consumer<InventoryClickEvent> inventoryClickEvent;
    private Consumer<InventoryClickEvent> postInventoryClickEvent;
    private Consumer<InventoryDragEvent> inventoryDragEvent;
    private Consumer<InventoryCloseEvent> inventoryCloseEvent;
    private final DefaultMenuHolder defaultMenuHolder;

    public BukkitMenu(@NonNull InventoryType inventoryType, @NonNull String title, int page) {
        if (inventoryType == null) {
            throw new NullPointerException("inventoryType is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        this.inventoryType = inventoryType;
        this.title = title;
        this.size = inventoryType.getDefaultSize();
        this.placeholders = new HashMap<String, Object>();
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = false;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (InventoryType)this.inventoryType, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).build(), false));
    }

    public BukkitMenu(@NonNull InventoryType inventoryType, @NonNull String title, @NonNull Map<String, Object> placeholders, int page) {
        if (inventoryType == null) {
            throw new NullPointerException("inventoryType is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        this.inventoryType = inventoryType;
        this.title = title;
        this.size = inventoryType.getDefaultSize();
        this.placeholders = placeholders;
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = true;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (InventoryType)this.inventoryType, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).putAll(placeholders).build(), true));
    }

    public BukkitMenu(@NonNull InventoryType inventoryType, @NonNull String title, @NonNull Map<String, Object> placeholders, int page, boolean colorizePlaceholders) {
        if (inventoryType == null) {
            throw new NullPointerException("inventoryType is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        this.inventoryType = inventoryType;
        this.title = title;
        this.size = inventoryType.getDefaultSize();
        this.placeholders = placeholders;
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = colorizePlaceholders;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (InventoryType)this.inventoryType, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).putAll(placeholders).build(), colorizePlaceholders));
    }

    public BukkitMenu(@NonNull String title, int rows, int page) {
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        this.inventoryType = InventoryType.CHEST;
        this.title = title;
        this.size = rows > 6 ? 54 : rows * 9;
        this.placeholders = new HashMap<String, Object>();
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = false;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (int)this.size, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).build(), false));
    }

    public BukkitMenu(@NonNull String title, @NonNull Map<String, Object> placeholders, int rows, int page) {
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        this.inventoryType = InventoryType.CHEST;
        this.title = title;
        this.size = rows > 6 ? 54 : rows * 9;
        this.placeholders = placeholders;
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = true;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (int)this.size, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).putAll(placeholders).build(), true));
    }

    public BukkitMenu(@NonNull String title, @NonNull Map<String, Object> placeholders, int rows, int page, boolean colorizePlaceholders) {
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        this.inventoryType = InventoryType.CHEST;
        this.title = title;
        this.size = rows > 6 ? 54 : rows * 9;
        this.placeholders = placeholders;
        this.defaultMenuHolder = new DefaultMenuHolder(this);
        this.colorizePlaceholders = colorizePlaceholders;
        this.inventory = Bukkit.createInventory((InventoryHolder)this.defaultMenuHolder, (int)this.size, (String)StringColorUtil.fixColor(title, new MapBuilder<String, Integer>().put("page", Integer.valueOf(page)).putAll(placeholders).build(), colorizePlaceholders));
    }

    @Override
    public BukkitMenu addItem(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (this.inventory.getItem(slot) != null) continue;
            this.inventory.setItem(slot, itemStack);
            return this;
        }
        return this;
    }

    @Override
    public BukkitMenu addItem(@NonNull ItemStack itemStack, @NonNull List<Integer> applySlots) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (applySlots == null) {
            throw new NullPointerException("applySlots is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (!applySlots.contains(slot) || this.inventory.getItem(slot) != null) continue;
            this.inventory.setItem(slot, itemStack);
            return this;
        }
        return this;
    }

    @Override
    public BukkitMenu addItem(@NonNull ItemStack itemStack, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (this.inventory.getItem(slot) != null) continue;
            this.defaultMenuHolder.setActionOnSlot(slot, event);
            this.inventory.setItem(slot, itemStack);
            return this;
        }
        return this;
    }

    @Override
    public BukkitMenu addItem(@NonNull ItemStack itemStack, @NonNull List<Integer> applySlots, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (applySlots == null) {
            throw new NullPointerException("applySlots is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (!applySlots.contains(slot) || this.inventory.getItem(slot) != null) continue;
            this.defaultMenuHolder.setActionOnSlot(slot, event);
            this.inventory.setItem(slot, itemStack);
            return this;
        }
        return this;
    }

    @Override
    public BukkitMenu setItem(int slot, @NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        this.inventory.setItem(slot, itemStack);
        return this;
    }

    @Override
    public BukkitMenu setItem(int slot, @NonNull ItemStack itemStack, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        this.defaultMenuHolder.setActionOnSlot(slot, event);
        this.inventory.setItem(slot, itemStack);
        return this;
    }

    @Override
    public BukkitMenu setItem(int x, int z, @NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setItem(slot, itemStack);
        return this;
    }

    @Override
    public BukkitMenu setItem(int x, int z, @NonNull ItemStack itemStack, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setItem(slot, itemStack, event);
        return this;
    }

    @Override
    public BukkitMenu setItem(int[] slots, @NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        for (int slot : slots) {
            this.setItem(slot, itemStack);
        }
        return this;
    }

    @Override
    public BukkitMenu setItem(int[] slots, @NonNull ItemStack itemStack, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        for (int slot : slots) {
            this.setItem(slot, itemStack, event);
        }
        return this;
    }

    @Override
    public BukkitMenu fillInventoryWith(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (this.inventory.getItem(slot) != null) continue;
            this.inventory.setItem(slot, itemStack);
        }
        return this;
    }

    @Override
    public BukkitMenu fillInventoryWith(@NonNull ItemStack itemStack, @NonNull Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (event == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        for (int slot = 0; slot < this.size; ++slot) {
            if (this.inventory.getItem(slot) != null) continue;
            this.inventory.setItem(slot, itemStack);
            this.defaultMenuHolder.setActionOnSlot(slot, event);
        }
        return this;
    }

    @Override
    public DefaultMenuHolder getHolder() {
        return this.defaultMenuHolder;
    }

    @Override
    public BukkitMenu open(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        this.getHolder().open(humanEntity);
        return this;
    }

    @Override
    public BukkitMenuPaginated toPaginated() {
        return new BukkitMenuPaginated(this);
    }

    @Override
    public BukkitMenu dispose() {
        this.getHolder().dispose();
        return this;
    }

    public BukkitMenu cloneMenu(int slot) {
        BukkitMenu bukkitMenu = this.inventoryType.equals((Object)InventoryType.CHEST) ? new BukkitMenu(this.title, this.placeholders, this.size / 9, slot, this.colorizePlaceholders) : new BukkitMenu(this.inventoryType, this.title, this.placeholders, slot, this.colorizePlaceholders);
        bukkitMenu.setCancelInventoryClick(this.cancelInventoryClick);
        bukkitMenu.setDisposeWhenClose(this.disposeWhenClose);
        bukkitMenu.getInventory().setContents(this.inventory.getContents());
        this.getHolder().getSlotActions().forEach((integer, inventoryClickEventConsumer) -> bukkitMenu.getHolder().setActionOnSlot((int)integer, (Consumer<InventoryClickEvent>)inventoryClickEventConsumer));
        return bukkitMenu;
    }

    public BukkitMenu setCancelInventoryClick(boolean cancelInventoryClick) {
        this.cancelInventoryClick = cancelInventoryClick;
        this.defaultMenuHolder.setCancelInventoryClick(cancelInventoryClick);
        return this;
    }

    public BukkitMenu setDisposeWhenClose(boolean disposeWhenClose) {
        this.disposeWhenClose = disposeWhenClose;
        this.defaultMenuHolder.setDisposeWhenClose(disposeWhenClose);
        return this;
    }

    public BukkitMenu setInventoryCloseEvent(Consumer<InventoryCloseEvent> inventoryCloseEvent) {
        this.inventoryCloseEvent = inventoryCloseEvent;
        this.defaultMenuHolder.setInventoryCloseEvent(inventoryCloseEvent);
        return this;
    }

    public BukkitMenu setInventoryClickEvent(Consumer<InventoryClickEvent> inventoryClickEvent) {
        this.inventoryClickEvent = inventoryClickEvent;
        this.defaultMenuHolder.setInventoryClickEvent(inventoryClickEvent);
        return this;
    }

    public BukkitMenu setPostInventoryClickEvent(Consumer<InventoryClickEvent> postInventoryClickEvent) {
        this.postInventoryClickEvent = postInventoryClickEvent;
        this.defaultMenuHolder.setPostInventoryClickEvent(postInventoryClickEvent);
        return this;
    }

    public BukkitMenu setInventoryDragEvent(Consumer<InventoryDragEvent> inventoryDragEvent) {
        this.inventoryDragEvent = inventoryDragEvent;
        this.defaultMenuHolder.setInventoryDragEvent(inventoryDragEvent);
        return this;
    }

    @Generated
    public InventoryType getInventoryType() {
        return this.inventoryType;
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public int getSize() {
        return this.size;
    }

    @Generated
    public Map<String, Object> getPlaceholders() {
        return this.placeholders;
    }

    @Generated
    public Inventory getInventory() {
        return this.inventory;
    }

    @Generated
    public boolean isColorizePlaceholders() {
        return this.colorizePlaceholders;
    }

    @Generated
    public boolean isCancelInventoryClick() {
        return this.cancelInventoryClick;
    }

    @Generated
    public boolean isDisposeWhenClose() {
        return this.disposeWhenClose;
    }

    @Generated
    public Consumer<InventoryClickEvent> getInventoryClickEvent() {
        return this.inventoryClickEvent;
    }

    @Generated
    public Consumer<InventoryClickEvent> getPostInventoryClickEvent() {
        return this.postInventoryClickEvent;
    }

    @Generated
    public Consumer<InventoryDragEvent> getInventoryDragEvent() {
        return this.inventoryDragEvent;
    }

    @Generated
    public Consumer<InventoryCloseEvent> getInventoryCloseEvent() {
        return this.inventoryCloseEvent;
    }
}

