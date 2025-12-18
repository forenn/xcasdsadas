/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.configuration;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import java.lang.reflect.Type;
import java.util.List;

public interface CodecRegistry
extends CodecProvider {
    public <T> Codec<T> get(Class<T> var1);

    default public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments) {
        throw Assertions.fail("This method should have been overridden but was not.");
    }
}

