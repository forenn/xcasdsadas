/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidSenderException;
import java.util.Collections;
import lombok.NonNull;
import org.bukkit.entity.Player;

public class PlayerBind
implements BindResolver<Player> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Player.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public Player resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (!(sender.getHandler() instanceof Player)) {
            throw new InvalidSenderException(Collections.singletonList(DreamSender.Type.CLIENT), "Sender type is unacceptable (" + (Object)((Object)sender.getType()) + ")");
        }
        return (Player)sender.getHandler();
    }
}

