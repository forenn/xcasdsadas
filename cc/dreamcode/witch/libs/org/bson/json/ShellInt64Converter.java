/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellInt64Converter
implements Converter<Long> {
    ShellInt64Converter() {
    }

    @Override
    public void convert(Long value, StrictJsonWriter writer) {
        if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
            writer.writeRaw(String.format("NumberLong(%d)", value));
        } else {
            writer.writeRaw(String.format("NumberLong(\"%d\")", value));
        }
    }
}

