/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.conversions;

import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonValueCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.CollectionCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.DocumentCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.EnumCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.IterableCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.JsonObjectCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.MapCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.ValueCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistries;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.jsr310.Jsr310CodecProvider;
import java.util.Arrays;

public interface Bson {
    public static final CodecRegistry DEFAULT_CODEC_REGISTRY = CodecRegistries.fromProviders(Arrays.asList(new ValueCodecProvider(), new BsonValueCodecProvider(), new DocumentCodecProvider(), new CollectionCodecProvider(), new IterableCodecProvider(), new MapCodecProvider(), new Jsr310CodecProvider(), new JsonObjectCodecProvider(), new BsonCodecProvider(), new EnumCodecProvider()));

    public <TDocument> BsonDocument toBsonDocument(Class<TDocument> var1, CodecRegistry var2);

    default public BsonDocument toBsonDocument() {
        return this.toBsonDocument(BsonDocument.class, DEFAULT_CODEC_REGISTRY);
    }
}

