/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.jsr310;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecConfigurationException;

abstract class DateTimeBasedCodec<T>
implements Codec<T> {
    DateTimeBasedCodec() {
    }

    long validateAndReadDateTime(BsonReader reader) {
        BsonType currentType = reader.getCurrentBsonType();
        if (!currentType.equals((Object)BsonType.DATE_TIME)) {
            throw new CodecConfigurationException(String.format("Could not decode into %s, expected '%s' BsonType but got '%s'.", new Object[]{this.getEncoderClass().getSimpleName(), BsonType.DATE_TIME, currentType}));
        }
        return reader.readDateTime();
    }
}

