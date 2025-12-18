/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import lombok.NonNull;

public class MapBuilder<K, V> {
    private final Map<K, V> map;

    public MapBuilder() {
        this.map = new HashMap();
    }

    public MapBuilder(boolean weak) {
        this.map = weak ? new WeakHashMap() : new HashMap();
    }

    public static <K, V> MapBuilder<K, V> builder() {
        return new MapBuilder<K, V>();
    }

    public static <K, V> MapBuilder<K, V> builder(boolean weak) {
        return new MapBuilder<K, V>(weak);
    }

    public static <K, V> Map<K, V> of() {
        return new HashMap();
    }

    public static <K, V> Map<K, V> of(K k1, V v1) {
        return new MapBuilder<K, V>().put(k1, v1).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).put(k7, v7).build();
    }

    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        return new MapBuilder<K, V>().put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).put(k7, v7).put(k8, v8).build();
    }

    public static <K, V> Map<K, V> ofWeak() {
        return new WeakHashMap();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1) {
        return new MapBuilder<K, V>(true).put(k1, v1).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).put(k7, v7).build();
    }

    public static <K, V> Map<K, V> ofWeak(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        return new MapBuilder<K, V>(true).put(k1, v1).put(k2, v2).put(k3, v3).put(k4, v4).put(k5, v5).put(k6, v6).put(k7, v7).put(k8, v8).build();
    }

    public MapBuilder<K, V> put(K k, V v) {
        this.map.put(k, v);
        return this;
    }

    public MapBuilder<K, V> put(K[] array, V v) {
        Arrays.stream(array).forEach(k -> this.put(k, v));
        return this;
    }

    public MapBuilder<K, V> putAll(@NonNull Map<? extends K, ? extends V> map) {
        if (map == null) {
            throw new NullPointerException("map is marked non-null but is null");
        }
        this.map.putAll(map);
        return this;
    }

    public Map<K, V> build() {
        return this.map;
    }
}

