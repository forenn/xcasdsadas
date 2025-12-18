/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.GameMode
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind.player;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidSenderException;
import java.util.Collections;
import lombok.NonNull;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class PlayerGamemodeBind
implements BindResolver<GameMode> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return GameMode.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public GameMode resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (!(sender.getHandler() instanceof Player)) {
            throw new InvalidSenderException(Collections.singletonList(DreamSender.Type.CLIENT), "Sender type is unacceptable (" + (Object)((Object)sender.getType()) + ")");
        }
        Player player = (Player)sender.getHandler();
        return player.getGameMode();
    }
}

