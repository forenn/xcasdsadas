/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.Material
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.command;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.WitchService;
import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Arg;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Async;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Command;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Completion;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Completions;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Permission;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNotice;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.TimeUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.configs.exception.OkaeriException;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.Tasker;
import cc.dreamcode.witch.potion.PotionItem;
import java.util.Optional;
import lombok.Generated;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

@Command(name="awitch")
public class AdminWitchCommand
implements CommandBase {
    private final WitchPlugin witchPlugin;
    private final PluginConfig pluginConfig;
    private final MessageConfig messageConfig;
    private final WitchService witchService;
    private final Tasker tasker;

    @Permission(value="dream-witch.give")
    @Completion(arg="target", value={"all", "@all-players"})
    @Executor(path="give shard", description="Nadaje smoczy odlamek graczowi.")
    void give(CommandSender sender, @Arg String target, @Arg int amount) {
        if (target.equals("all")) {
            this.witchPlugin.getServer().getOnlinePlayers().forEach(player -> {
                this.witchService.givePlayerShard((Player)player, amount);
                this.messageConfig.playerShardItemRecive.send((CommandSender)player, new MapBuilder<String, Integer>().put("shard-amount", Integer.valueOf(amount)).build());
            });
            this.messageConfig.playerShardItemAddAll.send(sender, new MapBuilder<String, Integer>().put("shard-amount", Integer.valueOf(amount)).build());
            return;
        }
        Player targetPlayer = this.witchPlugin.getServer().getPlayerExact(target);
        if (targetPlayer == null) {
            this.messageConfig.playerNotFound.send(sender);
            return;
        }
        this.witchService.givePlayerShard(targetPlayer, amount);
        if (!sender.getName().equals(targetPlayer.getName())) {
            this.messageConfig.playerShardItemRecive.send((CommandSender)targetPlayer, new MapBuilder<String, Integer>().put("shard-amount", Integer.valueOf(amount)).build());
        }
        this.messageConfig.playerShardItemAdd.send(sender, new MapBuilder<String, String>().put("nick", targetPlayer.getName()).put("shard-amount", (String)((Object)Integer.valueOf(amount))).build());
    }

    @Permission(value="dream-witch.set")
    @Executor(path="set", description="Ustawia przedmiot smoczego odlamka.")
    BukkitNotice set(Player player) {
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (itemInHand.getType().equals((Object)Material.AIR)) {
            return this.messageConfig.holdingAir;
        }
        this.pluginConfig.shardItem = ItemBuilder.of(itemInHand).setAmount(1).breakColors().toItemStack();
        this.tasker.newSharedChain("config-ops").async(this.pluginConfig::save).execute();
        return this.messageConfig.shardSet;
    }

    @Permission(value="dream-witch.give")
    @Completions(value={@Completion(arg="target", value={"@all-players"}), @Completion(arg="id", value={"@item-list"})})
    @Executor(path="give potion", description="Nadaje graczowi eliksir.")
    BukkitNotice give(@Arg Player target, @Arg String id) {
        Optional<PotionItem> potion = Optional.ofNullable(this.pluginConfig.potionList.get(id));
        if (!potion.isPresent()) {
            return this.messageConfig.invalidPotion;
        }
        ItemBuilder item = ItemBuilder.of(potion.get().getItem()).withNbt((Plugin)this.witchPlugin, "id", id).fixColors();
        target.getInventory().addItem(new ItemStack[]{item.toItemStack()});
        return this.messageConfig.inventoryAdd;
    }

    @Async
    @Permission(value="dream-witch.reload")
    @Executor(path="reload", description="Przeladowuje konfiguracje.")
    BukkitNotice reload() {
        long time = System.currentTimeMillis();
        try {
            this.messageConfig.load();
            this.pluginConfig.load();
            return (BukkitNotice)this.messageConfig.reloaded.with("time", TimeUtil.format(System.currentTimeMillis() - time));
        } catch (OkaeriException | NullPointerException e) {
            e.printStackTrace();
            return (BukkitNotice)this.messageConfig.reloadError.with("error", e.getMessage());
        }
    }

    @Inject
    @Generated
    public AdminWitchCommand(WitchPlugin witchPlugin, PluginConfig pluginConfig, MessageConfig messageConfig, WitchService witchService, Tasker tasker) {
        this.witchPlugin = witchPlugin;
        this.pluginConfig = pluginConfig;
        this.messageConfig = messageConfig;
        this.witchService = witchService;
        this.tasker = tasker;
    }
}

