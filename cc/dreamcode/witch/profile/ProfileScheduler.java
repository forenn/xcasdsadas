/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.profile;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.scheduler.Scheduler;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.Tasker;
import cc.dreamcode.witch.profile.Profile;
import cc.dreamcode.witch.profile.ProfileCache;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Generated;
import org.bukkit.plugin.Plugin;

@Scheduler(delay=100L, interval=100L)
public class ProfileScheduler
implements Runnable {
    private final WitchPlugin witchPlugin;
    private final ProfileCache profileCache;
    private final Tasker tasker;

    @Override
    public void run() {
        AtomicInteger delay = new AtomicInteger();
        AtomicInteger players = new AtomicInteger();
        for (Profile profile : this.profileCache.getProfilesToSave()) {
            if (players.get() >= 10) {
                delay.getAndIncrement();
                players.set(0);
            }
            this.witchPlugin.getServer().getScheduler().runTaskLater((Plugin)this.witchPlugin, () -> this.tasker.newSharedChain("dbops:" + profile.getUniqueId()).supplyAsync(profile::save).execute(), (long)delay.get());
            players.getAndIncrement();
        }
        this.profileCache.clearProfilesToSave();
    }

    @Inject
    @Generated
    public ProfileScheduler(WitchPlugin witchPlugin, ProfileCache profileCache, Tasker tasker) {
        this.witchPlugin = witchPlugin;
        this.profileCache = profileCache;
        this.tasker = tasker;
    }
}

