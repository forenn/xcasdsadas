/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoInternalException;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ResponseBuffers;
import cc.dreamcode.witch.libs.org.bson.BsonBinaryReader;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.io.ByteBufferBsonInput;

public class ReplyMessage<T> {
    private final T document;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ReplyMessage(ResponseBuffers responseBuffers, Decoder<T> decoder, long requestId) {
        if (requestId != (long)responseBuffers.getReplyHeader().getResponseTo()) {
            throw new MongoInternalException(String.format("The responseTo (%d) in the response does not match the requestId (%d) in the request", responseBuffers.getReplyHeader().getResponseTo(), requestId));
        }
        try (ByteBufferBsonInput bsonInput = new ByteBufferBsonInput(responseBuffers.getBodyByteBuffer().duplicate());
             BsonBinaryReader reader = new BsonBinaryReader(bsonInput);){
            this.document = decoder.decode(reader, DecoderContext.builder().build());
        } finally {
            responseBuffers.reset();
        }
    }

    public T getDocument() {
        return this.document;
    }
}

