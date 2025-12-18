/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.base.DreamMenuPaginated;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.utilities.MenuUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.option.Option;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class BukkitMenuPaginated
implements DreamMenuPaginated<BukkitMenuPaginated, BukkitMenu, ItemStack, InventoryClickEvent, HumanEntity> {
    private final BukkitMenu menuPlatform;
    private final List<Integer> storageItemSlots;
    private final Map<Integer, BukkitMenu> bukkitMenuMap = new HashMap<Integer, BukkitMenu>();
    private final Map<UUID, Integer> cacheSlotPlayerViewing = new HashMap<UUID, Integer>();
    private BiConsumer<HumanEntity, Integer> nextPagePreEvent;
    private BiConsumer<HumanEntity, Integer> nextPageEvent;
    private BiConsumer<HumanEntity, Integer> nextPagePostEvent;
    private BiConsumer<HumanEntity, Integer> previousPagePreEvent;
    private BiConsumer<HumanEntity, Integer> previousPageEvent;
    private BiConsumer<HumanEntity, Integer> previousPagePostEvent;

    public BukkitMenuPaginated(@NonNull BukkitMenu menuPlatform) {
        if (menuPlatform == null) {
            throw new NullPointerException("menuPlatform is marked non-null but is null");
        }
        this.menuPlatform = menuPlatform;
        this.storageItemSlots = IntStream.rangeClosed(0, menuPlatform.getSize()).boxed().collect(Collectors.toList());
    }

    @Override
    public BukkitMenu getMenuPlatform() {
        return this.menuPlatform;
    }

    @Override
    public List<Integer> getStorageItemSlots() {
        return this.storageItemSlots;
    }

    @Override
    public Optional<BukkitMenu> getMenuByPage(int page) {
        return Optional.ofNullable(this.bukkitMenuMap.get(page));
    }

    @Override
    public Map<Integer, BukkitMenu> getMenuPages() {
        return Collections.unmodifiableMap(this.bukkitMenuMap);
    }

    @Override
    public int getSize() {
        return this.bukkitMenuMap.size();
    }

    @Override
    public List<HumanEntity> getViewers() {
        ArrayList<HumanEntity> viewers = new ArrayList<HumanEntity>();
        this.bukkitMenuMap.values().stream().map(bukkitMenu -> bukkitMenu.getInventory().getViewers()).forEach(viewers::addAll);
        return viewers;
    }

    @Override
    public int getPlayerPage(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        return this.cacheSlotPlayerViewing.getOrDefault(humanEntity.getUniqueId(), 0);
    }

    @Override
    public BukkitMenuPaginated setNextPageSlot(int slot, @NonNull Consumer<HumanEntity> nextPageReach) {
        if (nextPageReach == null) {
            throw new NullPointerException("nextPageReach is marked non-null but is null");
        }
        this.menuPlatform.getHolder().setActionOnSlot(slot, e -> {
            e.setCancelled(true);
            HumanEntity humanEntity = e.getWhoClicked();
            int nextPage = this.getPlayerPage(humanEntity) + 1;
            if (this.nextPagePreEvent != null) {
                this.nextPagePreEvent.accept(humanEntity, nextPage);
            }
            if (this.getSize() <= nextPage) {
                nextPageReach.accept(humanEntity);
                return;
            }
            if (this.nextPageEvent != null) {
                this.nextPageEvent.accept(humanEntity, nextPage);
            }
            this.open(nextPage, humanEntity);
            if (this.nextPagePostEvent != null) {
                this.nextPagePostEvent.accept(humanEntity, nextPage);
            }
        });
        return this;
    }

    @Override
    public BukkitMenuPaginated setNextPageSlot(int slot, @NonNull ItemStack itemStack, @NonNull Consumer<HumanEntity> nextPageReach) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (nextPageReach == null) {
            throw new NullPointerException("nextPageReach is marked non-null but is null");
        }
        this.setNextPageSlot(slot, (Consumer)nextPageReach);
        this.getMenuPlatform().setItem(slot, itemStack);
        return this;
    }

    @Override
    public BukkitMenuPaginated setNextPageSlot(int x, int z, @NonNull Consumer<HumanEntity> lastPageReach) {
        if (lastPageReach == null) {
            throw new NullPointerException("lastPageReach is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setNextPageSlot(slot, (Consumer)lastPageReach);
        return this;
    }

    @Override
    public BukkitMenuPaginated setNextPageSlot(int x, int z, @NonNull ItemStack itemStack, @NonNull Consumer<HumanEntity> lastPageReach) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (lastPageReach == null) {
            throw new NullPointerException("lastPageReach is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setNextPageSlot(slot, itemStack, lastPageReach);
        return this;
    }

    @Override
    public BukkitMenuPaginated setPreviousPageSlot(int slot, @NonNull Consumer<HumanEntity> firstPageReach) {
        if (firstPageReach == null) {
            throw new NullPointerException("firstPageReach is marked non-null but is null");
        }
        this.menuPlatform.getHolder().setActionOnSlot(slot, e -> {
            e.setCancelled(true);
            HumanEntity humanEntity = e.getWhoClicked();
            int previousPage = this.getPlayerPage(humanEntity) - 1;
            if (this.previousPagePreEvent != null) {
                this.previousPagePreEvent.accept(humanEntity, previousPage);
            }
            if (0 > previousPage) {
                firstPageReach.accept(humanEntity);
                return;
            }
            if (this.previousPageEvent != null) {
                this.previousPageEvent.accept(humanEntity, previousPage);
            }
            this.open(previousPage, humanEntity);
            if (this.previousPagePostEvent != null) {
                this.previousPagePostEvent.accept(humanEntity, previousPage);
            }
        });
        return this;
    }

    @Override
    public BukkitMenuPaginated setPreviousPageSlot(int slot, @NonNull ItemStack itemStack, @NonNull Consumer<HumanEntity> firstPageReach) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (firstPageReach == null) {
            throw new NullPointerException("firstPageReach is marked non-null but is null");
        }
        this.setPreviousPageSlot(slot, (Consumer)firstPageReach);
        this.getMenuPlatform().setItem(slot, itemStack);
        return this;
    }

    @Override
    public BukkitMenuPaginated setPreviousPageSlot(int x, int z, @NonNull Consumer<HumanEntity> firstPageReach) {
        if (firstPageReach == null) {
            throw new NullPointerException("firstPageReach is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setPreviousPageSlot(slot, (Consumer)firstPageReach);
        return this;
    }

    @Override
    public BukkitMenuPaginated setPreviousPageSlot(int x, int z, @NonNull ItemStack itemStack, @NonNull Consumer<HumanEntity> firstPageReach) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (firstPageReach == null) {
            throw new NullPointerException("firstPageReach is marked non-null but is null");
        }
        int slot = MenuUtil.countSlot(x, z);
        this.setPreviousPageSlot(slot, itemStack, firstPageReach);
        return this;
    }

    @Override
    public BukkitMenuPaginated addStorageItem(@NonNull BukkitMenu bukkitMenu, int page, @NonNull ItemStack itemStack, Consumer<InventoryClickEvent> event) {
        BukkitMenu nextMenu;
        int nextMenuSlot;
        if (bukkitMenu == null) {
            throw new NullPointerException("bukkitMenu is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        int slot = this.addItem(bukkitMenu, itemStack, this.storageItemSlots);
        if (slot != -1) {
            if (event != null) {
                bukkitMenu.getHolder().setActionOnSlot(slot, event.andThen(e -> {
                    if (e.isCancelled()) {
                        return;
                    }
                    bukkitMenu.getHolder().removeActionOnSlot(slot);
                }));
            }
            return this;
        }
        AtomicReference<BukkitMenu> nextMenuRef = new AtomicReference<BukkitMenu>(this.bukkitMenuMap.get(page + 1));
        if (nextMenuRef.get() == null) {
            nextMenuRef.set(this.getMenuPlatform().cloneMenu(page + 2));
            this.bukkitMenuMap.put(page + 1, nextMenuRef.get());
        }
        if ((nextMenuSlot = this.addItem(nextMenu = nextMenuRef.get(), itemStack, this.storageItemSlots)) != -1 && event != null) {
            nextMenu.getHolder().setActionOnSlot(nextMenuSlot, event.andThen(e -> {
                if (e.isCancelled()) {
                    return;
                }
                nextMenu.getHolder().removeActionOnSlot(nextMenuSlot);
            }));
        }
        return this;
    }

    @Override
    public BukkitMenuPaginated addStorageItem(@NonNull ItemStack itemStack, Consumer<InventoryClickEvent> event) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        Optional<Map.Entry> optionalMenu = this.bukkitMenuMap.entrySet().stream().max(Comparator.comparingInt(Map.Entry::getKey));
        if (optionalMenu.isPresent()) {
            int page = (Integer)optionalMenu.get().getKey();
            BukkitMenu bukkitMenu = (BukkitMenu)optionalMenu.get().getValue();
            this.addStorageItem(bukkitMenu, page, itemStack, event);
        } else {
            BukkitMenu bukkitMenu = this.getMenuPlatform().cloneMenu(1);
            this.bukkitMenuMap.put(0, bukkitMenu);
            this.addStorageItem(bukkitMenu, 0, itemStack, event);
        }
        return this;
    }

    @Override
    public BukkitMenuPaginated addStorageItem(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        this.addStorageItem(itemStack, (Consumer<InventoryClickEvent>)null);
        return this;
    }

    @Override
    public BukkitMenuPaginated addStorageItems(@NonNull List<ItemStack> list, Consumer<InventoryClickEvent> event) {
        if (list == null) {
            throw new NullPointerException("list is marked non-null but is null");
        }
        list.forEach(itemStack -> this.addStorageItem((ItemStack)itemStack, event));
        return this;
    }

    @Override
    public BukkitMenuPaginated addStorageItems(@NonNull List<ItemStack> list) {
        if (list == null) {
            throw new NullPointerException("list is marked non-null but is null");
        }
        this.addStorageItems((List)list, (Consumer)null);
        return this;
    }

    @Override
    public BukkitMenuPaginated open(int page, @NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        BukkitMenu bukkitMenu = this.bukkitMenuMap.get(page);
        if (bukkitMenu == null) {
            this.openFirstPage(humanEntity);
            return this;
        }
        this.cacheSlotPlayerViewing.put(humanEntity.getUniqueId(), page);
        bukkitMenu.getHolder().open(humanEntity);
        return this;
    }

    @Override
    public BukkitMenuPaginated openPage(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        this.open(this.getPlayerPage(humanEntity), humanEntity);
        return this;
    }

    @Override
    public BukkitMenuPaginated openFirstPage(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        Option.ofOptional(this.bukkitMenuMap.entrySet().stream().min(Comparator.comparingInt(Map.Entry::getKey)).map(Map.Entry::getKey)).ifPresentOrElse(page -> this.open((int)page, humanEntity), () -> {
            this.bukkitMenuMap.put(0, this.getMenuPlatform().cloneMenu(1));
            this.openFirstPage(humanEntity);
        });
        return this;
    }

    @Override
    public BukkitMenuPaginated openLastPage(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        this.bukkitMenuMap.entrySet().stream().max(Comparator.comparingInt(Map.Entry::getKey)).map(Map.Entry::getKey).ifPresent(page -> this.open((int)page, humanEntity));
        return this;
    }

    @Override
    public BukkitMenuPaginated dispose() {
        this.bukkitMenuMap.values().forEach(BukkitMenu::dispose);
        this.bukkitMenuMap.clear();
        this.cacheSlotPlayerViewing.clear();
        return this;
    }

    private int addItem(@NonNull BukkitMenu bukkitMenu, @NonNull ItemStack itemStack, @NonNull List<Integer> applySlots) {
        if (bukkitMenu == null) {
            throw new NullPointerException("bukkitMenu is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (applySlots == null) {
            throw new NullPointerException("applySlots is marked non-null but is null");
        }
        for (int slot = 0; slot < bukkitMenu.getSize(); ++slot) {
            if (!applySlots.contains(slot) || bukkitMenu.getInventory().getItem(slot) != null) continue;
            bukkitMenu.setItem(slot, itemStack);
            return slot;
        }
        return -1;
    }

    @Generated
    public BukkitMenuPaginated(BukkitMenu menuPlatform, List<Integer> storageItemSlots) {
        this.menuPlatform = menuPlatform;
        this.storageItemSlots = storageItemSlots;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getNextPagePreEvent() {
        return this.nextPagePreEvent;
    }

    @Generated
    public void setNextPagePreEvent(BiConsumer<HumanEntity, Integer> nextPagePreEvent) {
        this.nextPagePreEvent = nextPagePreEvent;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getNextPageEvent() {
        return this.nextPageEvent;
    }

    @Generated
    public void setNextPageEvent(BiConsumer<HumanEntity, Integer> nextPageEvent) {
        this.nextPageEvent = nextPageEvent;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getNextPagePostEvent() {
        return this.nextPagePostEvent;
    }

    @Generated
    public void setNextPagePostEvent(BiConsumer<HumanEntity, Integer> nextPagePostEvent) {
        this.nextPagePostEvent = nextPagePostEvent;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getPreviousPagePreEvent() {
        return this.previousPagePreEvent;
    }

    @Generated
    public void setPreviousPagePreEvent(BiConsumer<HumanEntity, Integer> previousPagePreEvent) {
        this.previousPagePreEvent = previousPagePreEvent;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getPreviousPageEvent() {
        return this.previousPageEvent;
    }

    @Generated
    public void setPreviousPageEvent(BiConsumer<HumanEntity, Integer> previousPageEvent) {
        this.previousPageEvent = previousPageEvent;
    }

    @Generated
    public BiConsumer<HumanEntity, Integer> getPreviousPagePostEvent() {
        return this.previousPagePostEvent;
    }

    @Generated
    public void setPreviousPagePostEvent(BiConsumer<HumanEntity, Integer> previousPagePostEvent) {
        this.previousPagePostEvent = previousPagePostEvent;
    }
}

