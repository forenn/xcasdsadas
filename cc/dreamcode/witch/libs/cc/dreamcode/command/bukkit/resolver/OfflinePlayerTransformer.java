/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.resolver;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.util.Arrays;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;

public class OfflinePlayerTransformer
implements ObjectTransformer<OfflinePlayer> {
    private final Plugin plugin;

    @Override
    public Class<?> getGeneric() {
        return OfflinePlayer.class;
    }

    @Override
    public Optional<OfflinePlayer> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return Arrays.stream(this.plugin.getServer().getOfflinePlayers()).filter(offlinePlayer -> offlinePlayer.getName() != null).filter(offlinePlayer -> offlinePlayer.getName().equalsIgnoreCase(input)).findAny();
    }

    @Generated
    public OfflinePlayerTransformer(Plugin plugin) {
        this.plugin = plugin;
    }
}

