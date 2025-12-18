/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.DBRef;
import cc.dreamcode.witch.libs.com.mongodb.DBRefCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

public class DBRefCodecProvider
implements CodecProvider {
    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        if (clazz == DBRef.class) {
            return new DBRefCodec(registry);
        }
        return null;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o != null && this.getClass() == o.getClass();
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "DBRefCodecProvider{}";
    }
}

