/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu;

import java.util.function.Consumer;
import lombok.NonNull;

public interface DreamMenuProvider<D, T, P> {
    public D createDefault(@NonNull String var1, int var2);

    public D createDefault(@NonNull String var1, int var2, @NonNull Consumer<D> var3);

    public D createDefault(@NonNull T var1, @NonNull String var2);

    public D createDefault(@NonNull T var1, @NonNull String var2, @NonNull Consumer<D> var3);

    public P createPaginated(@NonNull D var1);

    public P createPaginated(@NonNull D var1, @NonNull Consumer<D> var2);
}

