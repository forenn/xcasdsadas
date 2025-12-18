/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.ServicesManager
 */
package cc.dreamcode.witch.hook;

import cc.dreamcode.witch.WitchPlugin;
import lombok.NonNull;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

public class VaultHookService {
    private final Economy economy;

    public VaultHookService(WitchPlugin witchPlugin) {
        ServicesManager servicesManager = witchPlugin.getServer().getServicesManager();
        RegisteredServiceProvider rsp = servicesManager.getRegistration(Economy.class);
        if (rsp == null) {
            throw new RuntimeException("Cannot hook into Economy from Vault.");
        }
        this.economy = (Economy)rsp.getProvider();
    }

    public double getMoney(@NonNull OfflinePlayer offlinePlayer) {
        if (offlinePlayer == null) {
            throw new NullPointerException("offlinePlayer is marked non-null but is null");
        }
        return this.economy.getBalance(offlinePlayer);
    }

    public boolean withdraw(@NonNull OfflinePlayer offlinePlayer, double amount) {
        if (offlinePlayer == null) {
            throw new NullPointerException("offlinePlayer is marked non-null but is null");
        }
        return this.economy.withdrawPlayer(offlinePlayer, amount).transactionSuccess();
    }
}

