/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.base;

import java.util.List;
import java.util.function.Consumer;
import lombok.NonNull;

public interface DreamMenu<R, T, I, E, H, P> {
    public R addItem(@NonNull I var1);

    public R addItem(@NonNull I var1, @NonNull List<Integer> var2);

    public R addItem(@NonNull I var1, @NonNull Consumer<E> var2);

    public R addItem(@NonNull I var1, @NonNull List<Integer> var2, @NonNull Consumer<E> var3);

    public R setItem(int var1, @NonNull I var2);

    public R setItem(int var1, @NonNull I var2, @NonNull Consumer<E> var3);

    public R setItem(int var1, int var2, @NonNull I var3);

    public R setItem(int var1, int var2, @NonNull I var3, @NonNull Consumer<E> var4);

    public R setItem(int[] var1, @NonNull I var2);

    public R setItem(int[] var1, @NonNull I var2, @NonNull Consumer<E> var3);

    public R fillInventoryWith(@NonNull I var1);

    public R fillInventoryWith(@NonNull I var1, @NonNull Consumer<E> var2);

    public H getHolder();

    public R open(@NonNull P var1);

    public T toPaginated();

    public R dispose();
}

