/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

class ShellObjectIdConverter
implements Converter<ObjectId> {
    ShellObjectIdConverter() {
    }

    @Override
    public void convert(ObjectId value, StrictJsonWriter writer) {
        writer.writeRaw(String.format("ObjectId(\"%s\")", value.toHexString()));
    }
}

