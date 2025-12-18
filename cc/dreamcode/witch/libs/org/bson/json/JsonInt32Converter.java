/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class JsonInt32Converter
implements Converter<Integer> {
    JsonInt32Converter() {
    }

    @Override
    public void convert(Integer value, StrictJsonWriter writer) {
        writer.writeNumber(Integer.toString(value));
    }
}

