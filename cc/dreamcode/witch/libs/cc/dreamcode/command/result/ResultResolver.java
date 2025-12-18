/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.result;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import lombok.NonNull;

public interface ResultResolver {
    public boolean isAssignableFrom(@NonNull Class<?> var1);

    public void resolveResult(@NonNull DreamSender<?> var1, @NonNull Class<?> var2, @NonNull Object var3);
}

