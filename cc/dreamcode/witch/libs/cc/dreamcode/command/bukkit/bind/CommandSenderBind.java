/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import lombok.NonNull;
import org.bukkit.command.CommandSender;

public class CommandSenderBind
implements BindResolver<CommandSender> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return CommandSender.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public CommandSender resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        return (CommandSender)sender.getHandler();
    }
}

