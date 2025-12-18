/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.command.CommandSender
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.notice.NoticeSender;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.command.CommandSender;

public interface BukkitSender
extends NoticeSender<CommandSender> {
    public void sendAll();

    public void sendAll(@NonNull Map<String, Object> var1);

    public void sendAll(@NonNull Map<String, Object> var1, boolean var2);

    public void sendBroadcast();

    public void sendBroadcast(@NonNull Map<String, Object> var1);

    public void sendBroadcast(@NonNull Map<String, Object> var1, boolean var2);

    public void sendPermitted(@NonNull String var1);

    public void sendPermitted(@NonNull String var1, @NonNull Map<String, Object> var2);

    public void sendPermitted(@NonNull String var1, @NonNull Map<String, Object> var2, boolean var3);
}

