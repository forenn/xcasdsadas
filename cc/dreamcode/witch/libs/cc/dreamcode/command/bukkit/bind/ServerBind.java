/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Server
 *  org.bukkit.command.CommandSender
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import lombok.NonNull;
import org.bukkit.Server;
import org.bukkit.command.CommandSender;

public class ServerBind
implements BindResolver<Server> {
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Server.class.isAssignableFrom(type);
    }

    @Override
    @NonNull
    public Server resolveBind(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        CommandSender commandSender = (CommandSender)sender.getHandler();
        return commandSender.getServer();
    }
}

