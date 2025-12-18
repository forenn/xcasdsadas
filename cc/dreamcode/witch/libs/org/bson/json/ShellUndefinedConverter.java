/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonUndefined;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellUndefinedConverter
implements Converter<BsonUndefined> {
    ShellUndefinedConverter() {
    }

    @Override
    public void convert(BsonUndefined value, StrictJsonWriter writer) {
        writer.writeRaw("undefined");
    }
}

