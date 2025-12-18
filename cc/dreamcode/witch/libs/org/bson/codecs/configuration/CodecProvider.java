/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.configuration;

import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.lang.reflect.Type;
import java.util.List;

public interface CodecProvider {
    public <T> Codec<T> get(Class<T> var1, CodecRegistry var2);

    default public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments, CodecRegistry registry) {
        return this.get(clazz, registry);
    }
}

