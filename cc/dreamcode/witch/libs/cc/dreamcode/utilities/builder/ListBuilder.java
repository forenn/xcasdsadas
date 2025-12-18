/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;

public class ListBuilder<T> {
    private final List<T> list = new ArrayList<T>();

    public static <T> ListBuilder<T> builder() {
        return new ListBuilder<T>();
    }

    @SafeVarargs
    public static <T> List<T> of(T ... values) {
        return new ListBuilder<T>().addAll(Arrays.stream(values).collect(Collectors.toList())).build();
    }

    public ListBuilder<T> add(T t) {
        this.list.add(t);
        return this;
    }

    public ListBuilder<T> addAll(@NonNull Collection<? extends T> list) {
        if (list == null) {
            throw new NullPointerException("list is marked non-null but is null");
        }
        this.list.addAll(list);
        return this;
    }

    public List<T> build() {
        return this.list;
    }

    @Generated
    public ListBuilder() {
    }
}

