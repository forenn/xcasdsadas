/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class RelaxedExtendedJsonInt64Converter
implements Converter<Long> {
    RelaxedExtendedJsonInt64Converter() {
    }

    @Override
    public void convert(Long value, StrictJsonWriter writer) {
        writer.writeNumber(Long.toString(value));
    }
}

