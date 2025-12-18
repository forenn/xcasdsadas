/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class JsonStringConverter
implements Converter<String> {
    JsonStringConverter() {
    }

    @Override
    public void convert(String value, StrictJsonWriter writer) {
        writer.writeString(value);
    }
}

