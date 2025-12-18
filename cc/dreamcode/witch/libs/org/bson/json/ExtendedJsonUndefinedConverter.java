/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonUndefined;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ExtendedJsonUndefinedConverter
implements Converter<BsonUndefined> {
    ExtendedJsonUndefinedConverter() {
    }

    @Override
    public void convert(BsonUndefined value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeBoolean("$undefined", true);
        writer.writeEndObject();
    }
}

