/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.resolver;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class PlayerTransformer
implements ObjectTransformer<Player> {
    private final Plugin plugin;

    @Override
    public Class<?> getGeneric() {
        return Player.class;
    }

    @Override
    public Optional<Player> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return Optional.ofNullable(this.plugin.getServer().getPlayerExact(input));
    }

    @Generated
    public PlayerTransformer(Plugin plugin) {
        this.plugin = plugin;
    }
}

