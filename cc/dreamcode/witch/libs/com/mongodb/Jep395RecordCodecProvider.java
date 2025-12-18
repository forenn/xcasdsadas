/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.record.RecordCodecProvider;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class Jep395RecordCodecProvider
implements CodecProvider {
    @Nullable
    private static final CodecProvider RECORD_CODEC_PROVIDER;

    @Override
    @Nullable
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.get(clazz, Collections.emptyList(), registry);
    }

    @Override
    @Nullable
    public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments, CodecRegistry registry) {
        return RECORD_CODEC_PROVIDER != null ? RECORD_CODEC_PROVIDER.get(clazz, typeArguments, registry) : null;
    }

    public boolean hasRecordSupport() {
        return RECORD_CODEC_PROVIDER != null;
    }

    static {
        RecordCodecProvider possibleCodecProvider;
        try {
            Class.forName("java.lang.Record");
            Class.forName("cc.dreamcode.witch.libs.org.bson.codecs.record.RecordCodecProvider");
            possibleCodecProvider = new RecordCodecProvider();
        } catch (ClassNotFoundException | UnsupportedClassVersionError e) {
            possibleCodecProvider = null;
        }
        RECORD_CODEC_PROVIDER = possibleCodecProvider;
    }
}

