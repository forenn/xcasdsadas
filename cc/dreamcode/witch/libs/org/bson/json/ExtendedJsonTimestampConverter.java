/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ExtendedJsonTimestampConverter
implements Converter<BsonTimestamp> {
    ExtendedJsonTimestampConverter() {
    }

    @Override
    public void convert(BsonTimestamp value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeStartObject("$timestamp");
        writer.writeNumber("t", Long.toUnsignedString(Integer.toUnsignedLong(value.getTime())));
        writer.writeNumber("i", Long.toUnsignedString(Integer.toUnsignedLong(value.getInc())));
        writer.writeEndObject();
        writer.writeEndObject();
    }
}

