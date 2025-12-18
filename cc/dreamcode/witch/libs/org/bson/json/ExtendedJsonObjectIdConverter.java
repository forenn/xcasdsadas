/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

class ExtendedJsonObjectIdConverter
implements Converter<ObjectId> {
    ExtendedJsonObjectIdConverter() {
    }

    @Override
    public void convert(ObjectId value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeString("$oid", value.toHexString());
        writer.writeEndObject();
    }
}

