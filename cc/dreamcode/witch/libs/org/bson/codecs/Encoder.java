/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;

public interface Encoder<T> {
    public void encode(BsonWriter var1, T var2, EncoderContext var3);

    public Class<T> getEncoderClass();
}

