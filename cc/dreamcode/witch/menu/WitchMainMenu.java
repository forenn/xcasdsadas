/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.menu;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.WitchService;
import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.hook.VaultHook;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.setup.BukkitMenuPlayerSetup;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.PluginHookManager;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.RandomUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.TimeUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.menu.WitchPotionsMenu;
import cc.dreamcode.witch.menu.WitchUpgradesMenu;
import cc.dreamcode.witch.potion.PotionItem;
import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.PotionItemSize;
import cc.dreamcode.witch.profile.Profile;
import cc.dreamcode.witch.profile.ProfileCache;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class WitchMainMenu
implements BukkitMenuPlayerSetup {
    private final WitchPlugin witchPlugin;
    private final PluginConfig pluginConfig;
    private final MessageConfig messageConfig;
    private final WitchService witchService;
    private final ProfileCache profileCache;
    private final BukkitMenuProvider bukkitMenuProvider;
    private final PluginHookManager pluginHookManager;

    @Override
    public BukkitMenu build(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        if (!(humanEntity instanceof Player)) {
            throw new RuntimeException("HumanEntity must be Player");
        }
        Player player = (Player)humanEntity;
        Optional<Profile> optionalProfile = this.profileCache.getCachedProfile(player.getUniqueId());
        if (!optionalProfile.isPresent()) {
            return this.bukkitMenuProvider.createDefault("&cOtworz ponownie menu!", 1);
        }
        Profile profile = optionalProfile.get();
        if (profile.getShopReset() <= System.currentTimeMillis()) {
            this.restockShop(profile);
        }
        this.checkPotionDurations(player, profile);
        BukkitMenuBuilder menuBuilder = this.pluginConfig.mainMenu;
        BukkitMenu bukkitMenu = menuBuilder.buildEmpty();
        menuBuilder.getItems().forEach((slot, item) -> {
            if (slot == this.pluginConfig.mainMenuListSlot) {
                bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack(), event -> {
                    WitchPotionsMenu witchPotionsMenu = this.witchPlugin.createInstance(WitchPotionsMenu.class);
                    witchPotionsMenu.build(event.getWhoClicked()).open(event.getWhoClicked());
                });
                return;
            }
            if (slot == this.pluginConfig.mainMenuUpgradeSlot) {
                bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack(), event -> {
                    WitchUpgradesMenu witchUpgradesMenu = this.witchPlugin.createInstance(WitchUpgradesMenu.class);
                    witchUpgradesMenu.build(event.getWhoClicked()).open(event.getWhoClicked());
                });
                return;
            }
            if (slot == this.pluginConfig.mainMenuRerollSlot) {
                bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack(), event -> {
                    if (this.witchService.getPlayerShards(player) < this.pluginConfig.mainMenuRerollCost) {
                        event.getWhoClicked().closeInventory();
                        this.messageConfig.cannotAffordTitle.send((CommandSender)player);
                        this.messageConfig.cannotAffordChat.send((CommandSender)player);
                        player.playSound(player.getLocation(), this.pluginConfig.cannotAfford, 1.0f, 1.0f);
                        return;
                    }
                    this.witchService.takePlayerShards(player, this.pluginConfig.mainMenuRerollCost);
                    this.restockShop(profile);
                    this.build((HumanEntity)player).open((HumanEntity)player);
                });
                return;
            }
            if (slot == this.pluginConfig.mainMenuActiveSlot) {
                ItemBuilder itemBuilder = ItemBuilder.of(item);
                profile.getActivePotions().forEach((type, potion) -> {
                    PotionItem potionItem = this.pluginConfig.potionList.get(potion.getId());
                    if (potionItem == null) {
                        return;
                    }
                    this.pluginConfig.mainMenuActivePotions.forEach(string -> itemBuilder.appendLore(StringUtil.replace(string, new MapBuilder<String, String>().put("name", this.pluginConfig.potionList.get(potion.getId()).getItem().getItemMeta().getDisplayName()).put("time", TimeUtil.formatSec((potion.getExpire() - System.currentTimeMillis()) / 1000L)).build())));
                });
                bukkitMenu.setItem((int)slot, itemBuilder.fixColors().toItemStack());
                return;
            }
            bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack());
        });
        profile.getShopItems().forEach(id -> {
            PotionItem potion = this.pluginConfig.potionList.get(id);
            if (potion == null) {
                return;
            }
            ItemBuilder item = ItemBuilder.of(potion.getItem()).appendLore(this.pluginConfig.mainMenuShopItemLore);
            if (potion.getMoneyPrice() > 0) {
                item.appendLore(this.pluginConfig.moneyFormat);
            }
            if (potion.getShardPrice() > 0) {
                item.appendLore(this.pluginConfig.shardFormat);
            }
            item.appendLore(" ", profile.getShopLimits().get((Object)potion.getSize()) >= 1 ? this.pluginConfig.mainMenuShopItemStatusTrue : this.pluginConfig.mainMenuShopItemStatusFalse);
            bukkitMenu.setItem((int)this.pluginConfig.mainMenuShopSlots.get((Object)potion.getSize()), item.fixColors(new MapBuilder<String, Integer>().put("limit", profile.getShopLimits().get((Object)potion.getSize())).put("money", (Integer)potion.getMoneyPrice()).put("shards", (Integer)potion.getShardPrice()).build()).toItemStack(), event -> {
                if (profile.getShopLimits().get((Object)potion.getSize()) <= 0) {
                    event.getWhoClicked().closeInventory();
                    this.messageConfig.alreadyBoughtTitle.send((CommandSender)player);
                    this.messageConfig.alreadyBoughtChat.send((CommandSender)player);
                    return;
                }
                if (!this.canAfford(player, potion)) {
                    event.getWhoClicked().closeInventory();
                    this.messageConfig.cannotAffordTitle.send((CommandSender)player);
                    this.messageConfig.cannotAffordChat.send((CommandSender)player);
                    player.playSound(player.getLocation(), this.pluginConfig.cannotAfford, 1.0f, 1.0f);
                    return;
                }
                this.removeItems(player, potion);
                event.getWhoClicked().closeInventory();
                if (potion.isRewardCommand()) {
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), (String)potion.getRewardCommand().replace("{player}", player.getName()));
                } else {
                    player.getInventory().addItem(new ItemStack[]{ItemBuilder.of(potion.getItem()).withNbt((Plugin)this.witchPlugin, "id", (String)id).fixColors().toItemStack()});
                }
                profile.getShopLimits().put(potion.getSize(), profile.getShopLimits().get((Object)potion.getSize()) - 1);
                this.profileCache.markProfileToSave(profile);
                this.messageConfig.purchase.send((CommandSender)player, Collections.singletonMap("item", potion.getItem().getItemMeta().getDisplayName()));
            });
        });
        return bukkitMenu;
    }

    private void restockShop(@NonNull Profile profile) {
        if (profile == null) {
            throw new NullPointerException("profile is marked non-null but is null");
        }
        this.pluginConfig.purchaseLimit.forEach((size, limit) -> profile.getShopLimits().put((PotionItemSize)((Object)size), (Integer)limit));
        profile.getShopItems().clear();
        Arrays.stream(PotionItemSize.values()).forEach(size -> {
            Map<String, PotionItem> filteredMap = this.pluginConfig.potionList.entrySet().stream().filter(potion -> ((PotionItem)potion.getValue()).getSize().equals(size)).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
            String[] keys = filteredMap.keySet().toArray(new String[0]);
            profile.getShopItems().add(keys[RandomUtil.nextInteger(keys.length)]);
        });
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Warsaw"));
        LocalDateTime midnight = LocalDateTime.of(today, LocalTime.MIDNIGHT).plusDays(1L);
        profile.setShopReset(midnight.toInstant(ZoneOffset.UTC).toEpochMilli());
        this.profileCache.markProfileToSave(profile);
    }

    private void checkPotionDurations(@NonNull Player player, @NonNull Profile profile) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (profile == null) {
            throw new NullPointerException("profile is marked non-null but is null");
        }
        ArrayList remove = new ArrayList();
        profile.getActivePotions().forEach((effect, potion) -> {
            if (potion.getExpire() <= System.currentTimeMillis()) {
                if (effect.equals((Object)PotionItemEffect.HEALTH)) {
                    this.witchService.setPlayerHeart(player, this.witchService.getPlayerHeart(player) - potion.getPower());
                }
                remove.add(effect);
            }
        });
        if (!remove.isEmpty()) {
            remove.forEach(profile.getActivePotions()::remove);
            this.profileCache.markProfileToSave(profile);
        }
    }

    private boolean canAfford(@NonNull Player player, @NonNull PotionItem potionItem) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (potionItem == null) {
            throw new NullPointerException("potionItem is marked non-null but is null");
        }
        if (this.witchService.getPlayerShards(player) < potionItem.getShardPrice()) {
            return false;
        }
        double money = this.pluginHookManager.get(VaultHook.class).map(vaultHook -> vaultHook.getMoney(player).orElse(0.0)).orElse(0.0);
        return !(money < (double)potionItem.getMoneyPrice());
    }

    private void removeItems(@NonNull Player player, @NonNull PotionItem potionItem) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (potionItem == null) {
            throw new NullPointerException("potionItem is marked non-null but is null");
        }
        if (potionItem.getShardPrice() > 0) {
            this.witchService.takePlayerShards(player, potionItem.getShardPrice());
        }
        if (potionItem.getMoneyPrice() > 0) {
            this.pluginHookManager.get(VaultHook.class).map(vaultHook -> vaultHook.withdraw(player, potionItem.getMoneyPrice()));
        }
    }

    @Inject
    @Generated
    public WitchMainMenu(WitchPlugin witchPlugin, PluginConfig pluginConfig, MessageConfig messageConfig, WitchService witchService, ProfileCache profileCache, BukkitMenuProvider bukkitMenuProvider, PluginHookManager pluginHookManager) {
        this.witchPlugin = witchPlugin;
        this.pluginConfig = pluginConfig;
        this.messageConfig = messageConfig;
        this.witchService = witchService;
        this.profileCache = profileCache;
        this.bukkitMenuProvider = bukkitMenuProvider;
        this.pluginHookManager = pluginHookManager;
    }
}

