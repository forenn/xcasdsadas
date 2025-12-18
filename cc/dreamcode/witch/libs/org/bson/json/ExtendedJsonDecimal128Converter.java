/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import cc.dreamcode.witch.libs.org.bson.types.Decimal128;

class ExtendedJsonDecimal128Converter
implements Converter<Decimal128> {
    ExtendedJsonDecimal128Converter() {
    }

    @Override
    public void convert(Decimal128 value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeName("$numberDecimal");
        writer.writeString(value.toString());
        writer.writeEndObject();
    }
}

