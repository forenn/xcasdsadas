/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.configuration;

import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class MapOfCodecsProvider
implements CodecProvider {
    private final Map<Class<?>, Codec<?>> codecsMap = new HashMap();

    MapOfCodecsProvider(List<? extends Codec<?>> codecsList) {
        for (Codec<?> codec : codecsList) {
            this.codecsMap.put(codec.getEncoderClass(), codec);
        }
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.codecsMap.get(clazz);
    }

    public String toString() {
        return "MapOfCodecsProvider{codecsMap=" + this.codecsMap + '}';
    }
}

