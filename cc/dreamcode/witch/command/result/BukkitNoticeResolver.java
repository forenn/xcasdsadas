/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.command.result;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNotice;
import lombok.NonNull;

public class BukkitNoticeResolver
implements ResultResolver {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return BukkitNotice.class.isAssignableFrom(type);
    }

    @Override
    public void resolveResult(@NonNull DreamSender<?> sender, @NonNull Class<?> type, @NonNull Object object) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        BukkitSender bukkitSender = (BukkitSender)sender;
        BukkitNotice BukkitNotice2 = (BukkitNotice)object;
        BukkitNotice2.send(bukkitSender.getHandler());
    }
}

