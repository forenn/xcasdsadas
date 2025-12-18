/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.record;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.record.RecordCodec;
import java.lang.reflect.Type;
import java.util.List;

public final class RecordCodecProvider
implements CodecProvider {
    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.get(clazz, List.of(), registry);
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments, CodecRegistry registry) {
        if (!Assertions.assertNotNull(clazz).isRecord()) {
            return null;
        }
        RecordCodec<T> result = new RecordCodec<T>(clazz, Assertions.assertNotNull(typeArguments), registry);
        return result;
    }
}

