/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import cc.dreamcode.witch.libs.org.bson.types.Decimal128;

class ShellDecimal128Converter
implements Converter<Decimal128> {
    ShellDecimal128Converter() {
    }

    @Override
    public void convert(Decimal128 value, StrictJsonWriter writer) {
        writer.writeRaw(String.format("NumberDecimal(\"%s\")", value.toString()));
    }
}

