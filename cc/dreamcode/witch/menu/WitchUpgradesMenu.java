/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.menu;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.WitchService;
import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.setup.BukkitMenuPlayerSetup;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.menu.WitchMainMenu;
import cc.dreamcode.witch.profile.Profile;
import cc.dreamcode.witch.profile.ProfileCache;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import cc.dreamcode.witch.upgrade.UpgradeItemLevel;
import cc.dreamcode.witch.upgrade.current.CurrentUpgrade;
import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

public class WitchUpgradesMenu
implements BukkitMenuPlayerSetup {
    private final WitchPlugin witchPlugin;
    private final PluginConfig pluginConfig;
    private final MessageConfig messageConfig;
    private final WitchService witchService;
    private final ProfileCache profileCache;
    private final BukkitMenuProvider bukkitMenuProvider;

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
        if (profile.getCurrentUpgrades().isEmpty()) {
            Arrays.stream(UpgradeItemEffect.values()).forEach(effect -> profile.getCurrentUpgrades().put((UpgradeItemEffect)((Object)effect), new CurrentUpgrade(0, this.pluginConfig.upgradesMenuLevelZero, 0.0)));
        }
        BukkitMenuBuilder menuBuilder = this.pluginConfig.upgradesMenu;
        BukkitMenu bukkitMenu = menuBuilder.buildEmpty();
        menuBuilder.getItems().forEach((slot, item) -> {
            if (slot == this.pluginConfig.upgradesMenuBackSlot) {
                bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack(), event -> {
                    WitchMainMenu witchMainMenu = this.witchPlugin.createInstance(WitchMainMenu.class);
                    witchMainMenu.build(event.getWhoClicked()).open(event.getWhoClicked());
                });
                return;
            }
            bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack());
        });
        this.pluginConfig.upgradeList.forEach(upgrade -> {
            int currentLevel = profile.getCurrentUpgrades().get((Object)upgrade.getEffect()).getLevel();
            int nextLevel = profile.getCurrentUpgrades().get((Object)upgrade.getEffect()).getLevel() + 1;
            ItemBuilder item = ItemBuilder.of(upgrade.getDisplay());
            upgrade.getLevels().forEach((i, level) -> item.appendLore(StringUtil.replace(level.getDescription(), new MapBuilder<String, String>().put("status_bright", currentLevel >= i ? this.pluginConfig.upgradeTrueBright : this.pluginConfig.upgradeFalseBright).put("status_dark", currentLevel >= i ? this.pluginConfig.upgradeTrueDark : this.pluginConfig.upgradeFalseDark).build())));
            item.appendLore(this.pluginConfig.upgradeAppendLore);
            bukkitMenu.setItem((int)this.pluginConfig.upgradesSlots.get((Object)upgrade.getEffect()), item.fixColors(new MapBuilder<String, String>().put("level", profile.getCurrentUpgrades().get((Object)upgrade.getEffect()).getCurrent()).put("cost", (String)(upgrade.getLevels().containsKey(nextLevel) ? Integer.valueOf(upgrade.getLevels().get(nextLevel).getCost()) : "0")).build()).toItemStack(), event -> {
                Optional<UpgradeItemLevel> optionalLevel = Optional.ofNullable(upgrade.getLevels().get(nextLevel));
                if (!optionalLevel.isPresent()) {
                    event.getWhoClicked().closeInventory();
                    this.messageConfig.upgradeMaxLevel.send((CommandSender)player);
                    return;
                }
                UpgradeItemLevel next = optionalLevel.get();
                if (this.witchService.getPlayerShards(player) < next.getCost()) {
                    event.getWhoClicked().closeInventory();
                    this.messageConfig.cannotAffordTitle.send((CommandSender)player);
                    this.messageConfig.cannotAffordChat.send((CommandSender)player);
                    player.playSound(player.getLocation(), this.pluginConfig.cannotAfford, 1.0f, 1.0f);
                    return;
                }
                event.getWhoClicked().closeInventory();
                this.witchService.takePlayerShards(player, next.getCost());
                profile.getCurrentUpgrades().put(upgrade.getEffect(), new CurrentUpgrade(nextLevel, next.getDisplay(), next.getPower()));
                this.profileCache.markProfileToSave(profile);
                this.messageConfig.upgradePurchaes.send((CommandSender)player, Collections.singletonMap("level", nextLevel));
            });
        });
        return bukkitMenu;
    }

    @Inject
    @Generated
    public WitchUpgradesMenu(WitchPlugin witchPlugin, PluginConfig pluginConfig, MessageConfig messageConfig, WitchService witchService, ProfileCache profileCache, BukkitMenuProvider bukkitMenuProvider) {
        this.witchPlugin = witchPlugin;
        this.pluginConfig = pluginConfig;
        this.messageConfig = messageConfig;
        this.witchService = witchService;
        this.profileCache = profileCache;
        this.bukkitMenuProvider = bukkitMenuProvider;
    }
}

