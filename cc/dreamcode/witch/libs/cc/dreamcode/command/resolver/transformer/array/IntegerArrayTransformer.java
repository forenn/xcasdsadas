/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import java.util.Optional;
import lombok.NonNull;

public class IntegerArrayTransformer
implements ArrayTransformer<Integer> {
    @Override
    public Class<?> getGeneric() {
        return Integer[].class;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Integer[].class.isAssignableFrom(type);
    }

    @Override
    public Optional<Integer[]> transform(@NonNull Class<?> type, @NonNull Object[] objects) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (objects == null) {
            throw new NullPointerException("objects is marked non-null but is null");
        }
        Integer[] array = new Integer[objects.length];
        for (int index = 0; index < objects.length; ++index) {
            array[index] = (Integer)objects[index];
        }
        return Optional.of(array);
    }
}

