/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.Validation;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public final class InventoryUtil {
    public static void giveItem(@NonNull Player player, @NonNull ItemStack itemStack) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        InventoryUtil.giveItems((Inventory)player.getInventory(), player.getLocation(), Collections.singletonList(itemStack));
    }

    public static void giveItems(@NonNull Player player, @NonNull List<ItemStack> itemStacks) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (itemStacks == null) {
            throw new NullPointerException("itemStacks is marked non-null but is null");
        }
        InventoryUtil.giveItems((Inventory)player.getInventory(), player.getLocation(), itemStacks);
    }

    public static void giveItem(@NonNull Player player, @NonNull Location location, @NonNull ItemStack itemStack) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        InventoryUtil.giveItems((Inventory)player.getInventory(), location, Collections.singletonList(itemStack));
    }

    public static void giveItem(@NonNull Inventory inventory, @NonNull Location location, @NonNull ItemStack itemStack) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        InventoryUtil.giveItems(inventory, location, Collections.singletonList(itemStack));
    }

    public static void giveItems(@NonNull Inventory inventory, @NonNull Location location, @NonNull List<ItemStack> itemStacks) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        if (itemStacks == null) {
            throw new NullPointerException("itemStacks is marked non-null but is null");
        }
        itemStacks.forEach(itemStack -> inventory.addItem(new ItemStack[]{itemStack}).values().forEach(noAdded -> Validation.nonNull(location.getWorld(), world -> world.dropItem(location, noAdded))));
    }

    public static void dropItem(@NonNull ItemStack itemStack, @NonNull Location location) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        InventoryUtil.dropItems(Collections.singletonList(itemStack), location);
    }

    public static void dropItems(@NonNull List<ItemStack> itemStacks, @NonNull Location location) {
        if (itemStacks == null) {
            throw new NullPointerException("itemStacks is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        itemStacks.forEach(itemStack -> Objects.requireNonNull(location.getWorld()).dropItem(location, itemStack));
    }

    public static void addItem(@NonNull ItemStack itemStack, @NonNull Inventory inventory) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        InventoryUtil.addItems(Collections.singletonList(itemStack), inventory);
    }

    public static void addItems(@NonNull List<ItemStack> itemStacks, @NonNull Inventory inventory) {
        if (itemStacks == null) {
            throw new NullPointerException("itemStacks is marked non-null but is null");
        }
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        itemStacks.forEach(xva$0 -> inventory.addItem(new ItemStack[]{xva$0}));
    }

    public static boolean hasSpace(@NonNull Inventory inventory, @NonNull ItemStack itemStack) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        Inventory newInv = Bukkit.createInventory(null, (int)inventory.getSize());
        newInv.setContents(inventory.getContents());
        return newInv.addItem(new ItemStack[]{itemStack.clone()}).isEmpty();
    }

    public static boolean hasSpace(@NonNull Inventory inventory, @NonNull List<ItemStack> itemStacks) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (itemStacks == null) {
            throw new NullPointerException("itemStacks is marked non-null but is null");
        }
        Inventory newInv = Bukkit.createInventory(null, (int)inventory.getSize());
        newInv.setContents(inventory.getContents());
        return itemStacks.stream().map(itemStack -> newInv.addItem(new ItemStack[]{itemStack}).values()).allMatch(Collection::isEmpty);
    }

    public static List<ItemStack> hasItem(@NonNull Inventory inventory, @NonNull ItemStack itemStack) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return Arrays.stream(inventory.getContents()).filter(scan -> scan.isSimilar(itemStack)).collect(Collectors.toList());
    }

    public static int countItems(@NonNull Inventory inventory, @NonNull ItemStack itemStack) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return Arrays.stream(inventory.getContents()).filter(Objects::nonNull).filter(scan -> scan.isSimilar(itemStack)).mapToInt(ItemStack::getAmount).sum();
    }

    public static int countColorizedItems(@NonNull Inventory inventory, @NonNull ItemStack itemStack) {
        if (inventory == null) {
            throw new NullPointerException("inventory is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return InventoryUtil.countItems(inventory, ItemBuilder.of(itemStack).fixColors().toItemStack());
    }

    @Generated
    private InventoryUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

