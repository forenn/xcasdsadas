/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ExtendedJsonDoubleConverter
implements Converter<Double> {
    ExtendedJsonDoubleConverter() {
    }

    @Override
    public void convert(Double value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeName("$numberDouble");
        writer.writeString(Double.toString(value));
        writer.writeEndObject();
    }
}

