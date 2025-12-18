/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  net.dzikoysk.funnyguilds.event.rank.PointsChangeEvent
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 */
package cc.dreamcode.witch.hook;

import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.profile.ProfileCache;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import lombok.Generated;
import net.dzikoysk.funnyguilds.event.rank.PointsChangeEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class FunnyGuildsController
implements Listener {
    private final ProfileCache profileCache;

    @EventHandler
    public void onPointsChange(PointsChangeEvent event) {
        this.profileCache.getCachedProfile(event.getAffected().getUUID()).ifPresent(profile -> {
            if (!profile.getCurrentUpgrades().containsKey((Object)UpgradeItemEffect.RANKING)) {
                return;
            }
            double multiplier = profile.getCurrentUpgrades().get((Object)UpgradeItemEffect.RANKING).getPower();
            if (multiplier <= 0.0) {
                return;
            }
            double points = (double)event.getPointsChange() * multiplier;
            event.setPointsChange((int)points);
        });
    }

    @Inject
    @Generated
    public FunnyGuildsController(ProfileCache profileCache) {
        this.profileCache = profileCache;
    }
}

