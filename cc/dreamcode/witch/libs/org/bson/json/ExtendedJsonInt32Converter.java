/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ExtendedJsonInt32Converter
implements Converter<Integer> {
    ExtendedJsonInt32Converter() {
    }

    @Override
    public void convert(Integer value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeName("$numberInt");
        writer.writeString(Integer.toString(value));
        writer.writeEndObject();
    }
}

