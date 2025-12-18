/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonNull;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class JsonNullConverter
implements Converter<BsonNull> {
    JsonNullConverter() {
    }

    @Override
    public void convert(BsonNull value, StrictJsonWriter writer) {
        writer.writeNull();
    }
}

