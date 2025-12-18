/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.gridfs.codecs;

import cc.dreamcode.witch.libs.com.mongodb.client.gridfs.codecs.GridFSFileCodec;
import cc.dreamcode.witch.libs.com.mongodb.client.gridfs.model.GridFSFile;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

public final class GridFSFileCodecProvider
implements CodecProvider {
    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        if (clazz.equals(GridFSFile.class)) {
            return new GridFSFileCodec(registry);
        }
        return null;
    }

    public String toString() {
        return "GridFSFileCodecProvider{}";
    }
}

