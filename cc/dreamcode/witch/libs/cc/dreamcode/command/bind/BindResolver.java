/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bind;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import lombok.NonNull;

public interface BindResolver<T> {
    public boolean isAssignableFrom(@NonNull Class<?> var1);

    @NonNull
    public T resolveBind(@NonNull DreamSender<?> var1);
}

