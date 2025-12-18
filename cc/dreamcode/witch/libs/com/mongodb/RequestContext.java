/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Stream;

public interface RequestContext {
    public <T> T get(Object var1);

    default public <T> T get(Class<T> key) {
        T v = this.get((Object)key);
        if (key.isInstance(v)) {
            return v;
        }
        throw new NoSuchElementException("Context does not contain a value of type " + key.getName());
    }

    @Nullable
    default public <T> T getOrDefault(Object key, @Nullable T defaultValue) {
        if (!this.hasKey(key)) {
            return defaultValue;
        }
        return this.get(key);
    }

    default public <T> Optional<T> getOrEmpty(Object key) {
        if (this.hasKey(key)) {
            return Optional.of(this.get(key));
        }
        return Optional.empty();
    }

    public boolean hasKey(Object var1);

    public boolean isEmpty();

    public void put(Object var1, Object var2);

    default public void putNonNull(Object key, @Nullable Object valueOrNull) {
        if (valueOrNull != null) {
            this.put(key, valueOrNull);
        }
    }

    public void delete(Object var1);

    public int size();

    public Stream<Map.Entry<Object, Object>> stream();
}

