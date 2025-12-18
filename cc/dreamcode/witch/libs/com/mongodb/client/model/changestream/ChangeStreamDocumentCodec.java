/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.ChangeStreamDocument;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.OperationTypeCodec;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.SplitEvent;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.TruncatedArray;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.UpdateDescription;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonValueCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistries;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModelBuilder;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoCodecProvider;

final class ChangeStreamDocumentCodec<TResult>
implements Codec<ChangeStreamDocument<TResult>> {
    private static final OperationTypeCodec OPERATION_TYPE_CODEC = new OperationTypeCodec();
    private final Codec<ChangeStreamDocument<TResult>> codec;

    ChangeStreamDocumentCodec(Class<TResult> fullDocumentClass, CodecRegistry codecRegistry) {
        ClassModelBuilder<ChangeStreamDocument> classModelBuilder = ClassModel.builder(ChangeStreamDocument.class);
        classModelBuilder.getProperty("fullDocument").codec(codecRegistry.get(fullDocumentClass));
        classModelBuilder.getProperty("fullDocumentBeforeChange").codec(codecRegistry.get(fullDocumentClass));
        ClassModel<ChangeStreamDocument> changeStreamDocumentClassModel = classModelBuilder.build();
        PojoCodecProvider provider = PojoCodecProvider.builder().register(MongoNamespace.class).register(UpdateDescription.class).register(SplitEvent.class).register(TruncatedArray.class).register(changeStreamDocumentClassModel).build();
        CodecRegistry registry = CodecRegistries.fromRegistries(CodecRegistries.fromProviders(provider, new BsonValueCodecProvider()), codecRegistry);
        this.codec = registry.get(ChangeStreamDocument.class);
    }

    @Override
    public ChangeStreamDocument<TResult> decode(BsonReader reader, DecoderContext decoderContext) {
        return (ChangeStreamDocument)this.codec.decode(reader, decoderContext);
    }

    @Override
    public void encode(BsonWriter writer, ChangeStreamDocument<TResult> value, EncoderContext encoderContext) {
        this.codec.encode(writer, value, encoderContext);
    }

    @Override
    public Class<ChangeStreamDocument<TResult>> getEncoderClass() {
        return ChangeStreamDocument.class;
    }
}

