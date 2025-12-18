/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonMinKey;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ExtendedJsonMinKeyConverter
implements Converter<BsonMinKey> {
    ExtendedJsonMinKeyConverter() {
    }

    @Override
    public void convert(BsonMinKey value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeNumber("$minKey", "1");
        writer.writeEndObject();
    }
}

