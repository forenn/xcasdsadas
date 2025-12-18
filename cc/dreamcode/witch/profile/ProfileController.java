/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 */
package cc.dreamcode.witch.profile;

import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.profile.ProfileCache;
import lombok.Generated;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ProfileController
implements Listener {
    private final ProfileCache profileCache;

    @EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=true)
    public void onPlayerJoin(PlayerJoinEvent event) {
        this.profileCache.createCachedProfile((HumanEntity)event.getPlayer());
    }

    @EventHandler(priority=EventPriority.LOW, ignoreCancelled=true)
    public void onPlayerQuit(PlayerQuitEvent event) {
        this.profileCache.removeCachedProfile(event.getPlayer().getUniqueId());
    }

    @Inject
    @Generated
    public ProfileController(ProfileCache profileCache) {
        this.profileCache = profileCache;
    }
}

