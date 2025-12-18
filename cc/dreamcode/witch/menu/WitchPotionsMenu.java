/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.menu;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.base.BukkitMenu;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.setup.BukkitMenuPlayerSetup;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.menu.WitchMainMenu;
import cc.dreamcode.witch.potion.PotionItemSize;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

public class WitchPotionsMenu
implements BukkitMenuPlayerSetup {
    private final WitchPlugin witchPlugin;
    private final PluginConfig pluginConfig;

    @Override
    public BukkitMenu build(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        if (!(humanEntity instanceof Player)) {
            throw new RuntimeException("HumanEntity must be Player");
        }
        BukkitMenuBuilder menuBuilder = this.pluginConfig.potionsMenu;
        BukkitMenu bukkitMenu = menuBuilder.buildEmpty();
        menuBuilder.getItems().forEach((slot, item) -> {
            if (slot == this.pluginConfig.potionsMenuBackSlot) {
                bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack(), event -> {
                    WitchMainMenu witchMainMenu = this.witchPlugin.createInstance(WitchMainMenu.class);
                    witchMainMenu.build(event.getWhoClicked()).open(event.getWhoClicked());
                });
                return;
            }
            bukkitMenu.setItem((int)slot, ItemBuilder.of(item).fixColors().toItemStack());
        });
        this.pluginConfig.potionList.values().stream().filter(potion -> !potion.getSize().equals((Object)PotionItemSize.OTHER)).forEach(potion -> bukkitMenu.setItem(potion.getSlot(), ItemBuilder.of(potion.getItem()).appendLore(this.pluginConfig.potionsMenuLore).fixColors().toItemStack()));
        return bukkitMenu;
    }

    @Inject
    @Generated
    public WitchPotionsMenu(WitchPlugin witchPlugin, PluginConfig pluginConfig) {
        this.witchPlugin = witchPlugin;
        this.pluginConfig = pluginConfig;
    }
}

