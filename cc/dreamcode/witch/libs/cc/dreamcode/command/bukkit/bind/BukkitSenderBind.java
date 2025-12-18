/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import lombok.NonNull;

public class BukkitSenderBind
implements BindResolver<BukkitSender> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return BukkitSender.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public BukkitSender resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        return (BukkitSender)sender;
    }
}

