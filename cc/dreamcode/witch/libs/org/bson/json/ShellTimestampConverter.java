/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellTimestampConverter
implements Converter<BsonTimestamp> {
    ShellTimestampConverter() {
    }

    @Override
    public void convert(BsonTimestamp value, StrictJsonWriter writer) {
        writer.writeRaw(String.format("Timestamp(%d, %d)", value.getTime(), value.getInc()));
    }
}

