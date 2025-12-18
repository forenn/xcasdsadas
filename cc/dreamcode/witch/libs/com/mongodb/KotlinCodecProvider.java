/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  cc.dreamcode.witch.libs.org.bson.codecs.kotlin.DataClassCodecProvider
 *  cc.dreamcode.witch.libs.org.bson.codecs.kotlinx.KotlinSerializerCodecProvider
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.kotlin.DataClassCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.kotlinx.KotlinSerializerCodecProvider;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class KotlinCodecProvider
implements CodecProvider {
    @Nullable
    private static final CodecProvider KOTLIN_SERIALIZABLE_CODEC_PROVIDER;
    @Nullable
    private static final CodecProvider DATA_CLASS_CODEC_PROVIDER;

    @Override
    @Nullable
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.get(clazz, Collections.emptyList(), registry);
    }

    @Override
    @Nullable
    public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments, CodecRegistry registry) {
        Codec<T> codec = null;
        if (KOTLIN_SERIALIZABLE_CODEC_PROVIDER != null) {
            codec = KOTLIN_SERIALIZABLE_CODEC_PROVIDER.get(clazz, typeArguments, registry);
        }
        if (codec == null && DATA_CLASS_CODEC_PROVIDER != null) {
            codec = DATA_CLASS_CODEC_PROVIDER.get(clazz, typeArguments, registry);
        }
        return codec;
    }

    static {
        KotlinSerializerCodecProvider possibleCodecProvider = null;
        try {
            Class.forName("cc.dreamcode.witch.libs.org.bson.codecs.kotlinx.KotlinSerializerCodecProvider");
            possibleCodecProvider = new KotlinSerializerCodecProvider();
        } catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        KOTLIN_SERIALIZABLE_CODEC_PROVIDER = possibleCodecProvider;
        possibleCodecProvider = null;
        try {
            Class.forName("cc.dreamcode.witch.libs.org.bson.codecs.kotlin.DataClassCodecProvider");
            possibleCodecProvider = new DataClassCodecProvider();
        } catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        DATA_CLASS_CODEC_PROVIDER = possibleCodecProvider;
    }
}

