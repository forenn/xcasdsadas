/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyCodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.TypeWithTypeParameters;

public interface PropertyCodecProvider {
    public <T> Codec<T> get(TypeWithTypeParameters<T> var1, PropertyCodecRegistry var2);
}

