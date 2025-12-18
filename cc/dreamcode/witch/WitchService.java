/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch;

import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.InventoryUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class WitchService {
    private final PluginConfig pluginConfig;

    public ItemStack createShard(int amount) {
        return ItemBuilder.of(this.pluginConfig.shardItem).setAmount(amount).fixColors().toItemStack();
    }

    public void givePlayerShard(@NonNull Player player, int amount) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        ItemStack shardItem = this.createShard(amount);
        player.getInventory().addItem(new ItemStack[]{shardItem}).forEach((i, item) -> player.getWorld().dropItem(player.getLocation(), item));
    }

    public int getPlayerItem(@NonNull Player player, @NonNull ItemStack itemStack) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return InventoryUtil.countColorizedItems((Inventory)player.getInventory(), itemStack);
    }

    public void takePlayerItem(@NonNull Player player, @NonNull ItemStack itemStack, int amount) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        player.getInventory().removeItem(new ItemStack[]{ItemBuilder.of(itemStack).setAmount(amount).fixColors().toItemStack()});
    }

    public int getPlayerShards(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.getPlayerItem(player, this.pluginConfig.shardItem);
    }

    public void takePlayerShards(@NonNull Player player, int amount) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        this.takePlayerItem(player, this.pluginConfig.shardItem, amount);
    }

    public double getPlayerHeart(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        AttributeInstance attributeInstance = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attributeInstance == null) {
            return -1.0;
        }
        return attributeInstance.getBaseValue() / 2.0;
    }

    public void setPlayerHeart(@NonNull Player player, double amount) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        AttributeInstance attributeInstance = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attributeInstance == null) {
            return;
        }
        attributeInstance.setBaseValue(amount * 2.0);
    }

    @Inject
    @Generated
    public WitchService(PluginConfig pluginConfig) {
        this.pluginConfig = pluginConfig;
    }
}

