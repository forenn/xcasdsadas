/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidSenderException;
import java.util.Collections;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

public class ConsoleCommandSenderBind
implements BindResolver<ConsoleCommandSender> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return CommandSender.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public ConsoleCommandSender resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (!(sender.getHandler() instanceof ConsoleCommandSender)) {
            throw new InvalidSenderException(Collections.singletonList(DreamSender.Type.CONSOLE), "Sender type is unacceptable (" + (Object)((Object)sender.getType()) + ")");
        }
        return (ConsoleCommandSender)sender.getHandler();
    }
}

