/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.internal;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class CodecCache {
    private final ConcurrentMap<CodecCacheKey, Codec<?>> codecCache = new ConcurrentHashMap();

    CodecCache() {
    }

    public <T> Codec<T> putIfAbsent(CodecCacheKey codecCacheKey, Codec<T> codec) {
        Assertions.assertNotNull(codec);
        Codec<T> prevCodec = this.codecCache.putIfAbsent(codecCacheKey, codec);
        return prevCodec == null ? codec : prevCodec;
    }

    public <T> Optional<Codec<T>> get(CodecCacheKey codecCacheKey) {
        Codec codec = (Codec)this.codecCache.get(codecCacheKey);
        return Optional.ofNullable(codec);
    }

    static final class CodecCacheKey {
        private final Class<?> clazz;
        private final List<Type> types;

        CodecCacheKey(Class<?> clazz, List<Type> types) {
            this.clazz = clazz;
            this.types = types;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            CodecCacheKey that = (CodecCacheKey)o;
            return this.clazz.equals(that.clazz) && Objects.equals(this.types, that.types);
        }

        public int hashCode() {
            return Objects.hash(this.clazz, this.types);
        }

        public String toString() {
            return "CodecCacheKey{clazz=" + this.clazz + ", types=" + this.types + '}';
        }
    }
}

