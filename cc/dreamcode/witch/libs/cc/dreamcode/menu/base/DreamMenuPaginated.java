/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.base;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import lombok.NonNull;

public interface DreamMenuPaginated<R, M, I, E, H> {
    public M getMenuPlatform();

    public List<Integer> getStorageItemSlots();

    public Optional<M> getMenuByPage(int var1);

    public Map<Integer, M> getMenuPages();

    public int getSize();

    public List<H> getViewers();

    public int getPlayerPage(@NonNull H var1);

    public R setNextPageSlot(int var1, @NonNull Consumer<H> var2);

    public R setNextPageSlot(int var1, @NonNull I var2, @NonNull Consumer<H> var3);

    public R setNextPageSlot(int var1, int var2, @NonNull Consumer<H> var3);

    public R setNextPageSlot(int var1, int var2, @NonNull I var3, @NonNull Consumer<H> var4);

    public R setPreviousPageSlot(int var1, @NonNull Consumer<H> var2);

    public R setPreviousPageSlot(int var1, @NonNull I var2, @NonNull Consumer<H> var3);

    public R setPreviousPageSlot(int var1, int var2, @NonNull Consumer<H> var3);

    public R setPreviousPageSlot(int var1, int var2, @NonNull I var3, @NonNull Consumer<H> var4);

    public R addStorageItem(@NonNull M var1, int var2, @NonNull I var3, Consumer<E> var4);

    public R addStorageItem(@NonNull I var1, Consumer<E> var2);

    public R addStorageItem(@NonNull I var1);

    public R addStorageItems(@NonNull List<I> var1, Consumer<E> var2);

    public R addStorageItems(@NonNull List<I> var1);

    public R open(int var1, @NonNull H var2);

    public R openPage(@NonNull H var1);

    public R openFirstPage(@NonNull H var1);

    public R openLastPage(@NonNull H var1);

    public R dispose();
}

