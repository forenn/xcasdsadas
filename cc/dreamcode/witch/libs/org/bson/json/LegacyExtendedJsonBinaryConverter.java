/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import java.util.Base64;

class LegacyExtendedJsonBinaryConverter
implements Converter<BsonBinary> {
    LegacyExtendedJsonBinaryConverter() {
    }

    @Override
    public void convert(BsonBinary value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeString("$binary", Base64.getEncoder().encodeToString(value.getData()));
        writer.writeString("$type", String.format("%02X", value.getType()));
        writer.writeEndObject();
    }
}

