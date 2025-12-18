/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind.player;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidSenderException;
import java.util.Collections;
import lombok.NonNull;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class PlayerInventoryBind
implements BindResolver<Inventory> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Inventory.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public Inventory resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (!(sender.getHandler() instanceof Player)) {
            throw new InvalidSenderException(Collections.singletonList(DreamSender.Type.CLIENT), "Sender type is unacceptable (" + (Object)((Object)sender.getType()) + ")");
        }
        Player player = (Player)sender.getHandler();
        return player.getInventory();
    }
}

