/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class JsonBooleanConverter
implements Converter<Boolean> {
    JsonBooleanConverter() {
    }

    @Override
    public void convert(Boolean value, StrictJsonWriter writer) {
        writer.writeBoolean(value);
    }
}

