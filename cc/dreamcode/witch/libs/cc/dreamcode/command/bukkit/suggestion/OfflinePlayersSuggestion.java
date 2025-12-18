/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.suggestion;

import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;

public class OfflinePlayersSuggestion
implements SuggestionSupplier {
    private final Plugin plugin;

    @Override
    public List<String> supply(@NonNull Class<?> paramType) {
        if (paramType == null) {
            throw new NullPointerException("paramType is marked non-null but is null");
        }
        return Arrays.stream(this.plugin.getServer().getOfflinePlayers()).map(OfflinePlayer::getName).filter(Objects::nonNull).collect(Collectors.toList());
    }

    @Generated
    public OfflinePlayersSuggestion(Plugin plugin) {
        this.plugin = plugin;
    }
}

