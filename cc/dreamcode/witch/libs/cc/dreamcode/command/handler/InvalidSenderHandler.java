/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.handler;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import java.util.List;
import lombok.NonNull;

public interface InvalidSenderHandler {
    public void handle(@NonNull DreamSender<?> var1, @NonNull List<DreamSender.Type> var2);
}

