/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonMinKey;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellMinKeyConverter
implements Converter<BsonMinKey> {
    ShellMinKeyConverter() {
    }

    @Override
    public void convert(BsonMinKey value, StrictJsonWriter writer) {
        writer.writeRaw("MinKey");
    }
}

