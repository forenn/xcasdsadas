/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.handler;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import java.util.Optional;
import lombok.NonNull;

public interface InvalidUsageHandler {
    public void handle(@NonNull DreamSender<?> var1, @NonNull Optional<CommandMeta> var2, @NonNull CommandInput var3);
}

