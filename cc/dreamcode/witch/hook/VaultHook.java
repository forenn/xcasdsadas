/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.hook;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.hook.VaultHookService;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.PluginHook;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.annotation.Hook;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

@Hook(name="vault")
public class VaultHook
implements PluginHook {
    private final WitchPlugin witchPlugin;
    private VaultHookService vaultHookService;

    @Override
    public void onInit() {
        this.vaultHookService = new VaultHookService(this.witchPlugin);
    }

    public Optional<Double> getMoney(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.vaultHookService == null) {
            return Optional.empty();
        }
        return Optional.of(this.vaultHookService.getMoney((OfflinePlayer)player));
    }

    public boolean withdraw(@NonNull Player player, double amount) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.vaultHookService == null) {
            return false;
        }
        return this.vaultHookService.withdraw((OfflinePlayer)player, amount);
    }

    @Inject
    @Generated
    public VaultHook(WitchPlugin witchPlugin) {
        this.witchPlugin = witchPlugin;
    }
}

