/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import lombok.NonNull;

public interface CommandRegistry {
    public void register(@NonNull CommandContext var1, @NonNull CommandMeta var2);

    public void unregister(@NonNull CommandContext var1);
}

