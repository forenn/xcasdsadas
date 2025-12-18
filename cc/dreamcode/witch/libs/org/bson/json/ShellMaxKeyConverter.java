/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonMaxKey;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellMaxKeyConverter
implements Converter<BsonMaxKey> {
    ShellMaxKeyConverter() {
    }

    @Override
    public void convert(BsonMaxKey value, StrictJsonWriter writer) {
        writer.writeRaw("MaxKey");
    }
}

