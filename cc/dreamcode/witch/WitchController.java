/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.event.player.PlayerElytraBoostEvent
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.block.BlockDropItemEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerRespawnEvent
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch;

import cc.dreamcode.witch.WitchService;
import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.MathUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.RandomUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbtUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.object.Duo;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.potion.PotionItem;
import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.active.ActivePotion;
import cc.dreamcode.witch.profile.Profile;
import cc.dreamcode.witch.profile.ProfileCache;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import com.destroystokyo.paper.event.player.PlayerElytraBoostEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.WeakHashMap;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;

public class WitchController
implements Listener {
    private final PluginConfig pluginConfig;
    private final MessageConfig messageConfig;
    private final WitchService witchService;
    private final ProfileCache profileCache;
    private final Map<UUID, List<ItemStack>> itemsToKeep = new HashMap<UUID, List<ItemStack>>();
    private final Map<UUID, Duo<Long, Duration>> fireworkBlock = new WeakHashMap<UUID, Duo<Long, Duration>>();

    @EventHandler
    public void onItemInteract(PlayerInteractEvent event) {
        if (!event.getAction().equals((Object)Action.RIGHT_CLICK_AIR) && !event.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK)) {
            return;
        }
        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        if (item == null) {
            return;
        }
        Optional<String> optionalId = ItemNbtUtil.getValueByPlugin(item, "id");
        if (!optionalId.isPresent()) {
            return;
        }
        PotionItem potion = this.pluginConfig.potionList.get(optionalId.get());
        if (potion == null) {
            this.messageConfig.potionNotExists.send((CommandSender)player);
            return;
        }
        event.setCancelled(true);
        this.profileCache.getCachedProfile(player.getUniqueId()).ifPresent(profile -> {
            if (profile.getActivePotions().containsKey((Object)potion.getEffect()) && profile.getActivePotions().get((Object)potion.getEffect()).getPower() >= potion.getPower()) {
                this.messageConfig.activeTitle.send((CommandSender)player);
                this.messageConfig.activeLower.send((CommandSender)player);
                return;
            }
            if (profile.getActivePotions().containsKey((Object)potion.getEffect()) && !player.isSneaking()) {
                this.messageConfig.activeTitle.send((CommandSender)player);
                this.messageConfig.activeChat.send((CommandSender)player);
                return;
            }
            if (profile.getActivePotions().containsKey((Object)potion.getEffect()) && player.isSneaking()) {
                if (potion.getEffect().equals((Object)PotionItemEffect.HEALTH)) {
                    this.witchService.setPlayerHeart(player, this.witchService.getPlayerHeart(player) - profile.getActivePotions().get((Object)potion.getEffect()).getPower());
                }
                profile.getActivePotions().remove((Object)potion.getEffect());
            }
            profile.getActivePotions().put(potion.getEffect(), new ActivePotion((String)optionalId.get(), potion.getPower(), System.currentTimeMillis() + potion.getDuration().toMillis()));
            this.messageConfig.potionActivated.send((CommandSender)player);
            this.witchService.takePlayerItem(player, item, 1);
            this.profileCache.markProfileToSave((Profile)profile);
            if (potion.getEffect().equals((Object)PotionItemEffect.HEALTH)) {
                this.witchService.setPlayerHeart(player, this.witchService.getPlayerHeart(player) + potion.getPower());
            }
        });
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) {
            return;
        }
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        this.profileCache.getCachedProfile(event.getDamager().getUniqueId()).ifPresent(profile -> {
            double lockTime;
            this.checkPotionDurations((Player)event.getDamager(), (Profile)profile);
            if (profile.getActivePotions().containsKey((Object)PotionItemEffect.STRENGTH)) {
                event.setDamage(event.getDamage() + profile.getActivePotions().get((Object)PotionItemEffect.STRENGTH).getPower());
            }
            if (profile.getCurrentUpgrades().containsKey((Object)UpgradeItemEffect.FIREWORK_LOCK) && (lockTime = profile.getCurrentUpgrades().get((Object)UpgradeItemEffect.FIREWORK_LOCK).getPower()) > 0.0 && RandomUtil.chance(this.pluginConfig.fireworkLockChance)) {
                this.fireworkBlock.put(event.getEntity().getUniqueId(), Duo.of(System.currentTimeMillis(), Duration.ofSeconds((int)lockTime)));
            }
            if (profile.getCurrentUpgrades().containsKey((Object)UpgradeItemEffect.STRENGTH) && RandomUtil.chance(profile.getCurrentUpgrades().get((Object)UpgradeItemEffect.STRENGTH).getPower())) {
                event.setDamage(event.getDamage() * 2.0);
                this.messageConfig.extraHitTarget.send((CommandSender)event.getEntity());
                this.messageConfig.extraHitAttacker.send((CommandSender)event.getDamager());
            }
        });
    }

    @EventHandler
    public void onEntityDamageByEntityBlock(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        Player player = (Player)event.getEntity();
        this.profileCache.getCachedProfile(player.getUniqueId()).ifPresent(profile -> {
            this.checkPotionDurations(player, (Profile)profile);
            if (profile.getActivePotions().containsKey((Object)PotionItemEffect.DURABILITY) && RandomUtil.chance(profile.getActivePotions().get((Object)PotionItemEffect.DURABILITY).getPower())) {
                event.setDamage(0.0);
                this.messageConfig.attackBlockTarget.send((CommandSender)event.getEntity());
                this.messageConfig.attackBlockAttacker.send((CommandSender)event.getDamager());
            }
            if (profile.getCurrentUpgrades().containsKey((Object)UpgradeItemEffect.HEAL) && RandomUtil.chance(profile.getCurrentUpgrades().get((Object)UpgradeItemEffect.HEAL).getPower())) {
                this.witchService.setPlayerHeart(player, this.witchService.getPlayerHeart(player));
                this.messageConfig.healPerk.send((CommandSender)player);
            }
        });
    }

    @EventHandler
    public void onPlayerDeathEvent(PlayerDeathEvent event) {
        List drops = event.getDrops();
        if (drops.isEmpty()) {
            return;
        }
        this.profileCache.getCachedProfile(event.getEntity().getUniqueId()).ifPresent(profile -> {
            this.checkPotionDurations(event.getEntity(), (Profile)profile);
            if (profile.getActivePotions().containsKey((Object)PotionItemEffect.MEMORY)) {
                int itemsToKeep = (int)Math.ceil((double)drops.size() * (profile.getActivePotions().get((Object)PotionItemEffect.MEMORY).getPower() / 100.0));
                Collections.shuffle(drops);
                ArrayList randomItems = new ArrayList(drops.subList(0, itemsToKeep));
                drops.removeAll(randomItems);
                this.itemsToKeep.put(event.getEntity().getUniqueId(), randomItems);
            }
        });
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        if (this.itemsToKeep.containsKey(player.getUniqueId())) {
            this.itemsToKeep.get(player.getUniqueId()).forEach(item -> player.getInventory().addItem(new ItemStack[]{item}));
            this.itemsToKeep.remove(player.getUniqueId());
        }
    }

    @EventHandler
    public void onBlockDrop(BlockDropItemEvent event) {
        this.profileCache.getCachedProfile(event.getPlayer().getUniqueId()).ifPresent(profile -> {
            this.checkPotionDurations(event.getPlayer(), (Profile)profile);
            if (profile.getActivePotions().containsKey((Object)PotionItemEffect.LUCKY) && RandomUtil.chance(profile.getActivePotions().get((Object)PotionItemEffect.LUCKY).getPower())) {
                event.getItems().forEach(item -> {
                    ItemStack itemStack = item.getItemStack();
                    itemStack.setAmount(itemStack.getAmount() * 2);
                    item.setItemStack(itemStack);
                });
            }
        });
    }

    @EventHandler
    public void onElytraBoost(PlayerElytraBoostEvent event) {
        Duration duration;
        Player player = event.getPlayer();
        if (!this.fireworkBlock.containsKey(player.getUniqueId())) {
            return;
        }
        Duo<Long, Duration> blockObject = this.fireworkBlock.get(player.getUniqueId());
        long time = blockObject.getFirst();
        Duration difference = MathUtil.difference(time, duration = blockObject.getSecond());
        if (MathUtil.isNegative(difference)) {
            this.fireworkBlock.remove(player.getUniqueId());
            return;
        }
        event.setCancelled(true);
        this.messageConfig.effectBlockFirework.send((CommandSender)player);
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

    @Inject
    @Generated
    public WitchController(PluginConfig pluginConfig, MessageConfig messageConfig, WitchService witchService, ProfileCache profileCache) {
        this.pluginConfig = pluginConfig;
        this.messageConfig = messageConfig;
        this.witchService = witchService;
        this.profileCache = profileCache;
    }
}

