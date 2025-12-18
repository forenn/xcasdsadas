/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import java.time.Duration;
import java.util.Optional;
import lombok.NonNull;

public class DurationArrayTransformer
implements ArrayTransformer<Duration> {
    @Override
    public Class<?> getGeneric() {
        return Duration[].class;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Duration[].class.isAssignableFrom(type);
    }

    @Override
    public Optional<Duration[]> transform(@NonNull Class<?> type, @NonNull Object[] objects) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (objects == null) {
            throw new NullPointerException("objects is marked non-null but is null");
        }
        Duration[] array = new Duration[objects.length];
        for (int index = 0; index < objects.length; ++index) {
            array[index] = (Duration)objects[index];
        }
        return Optional.of(array);
    }
}

