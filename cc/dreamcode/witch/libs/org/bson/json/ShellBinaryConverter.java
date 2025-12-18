/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import java.util.Base64;

class ShellBinaryConverter
implements Converter<BsonBinary> {
    ShellBinaryConverter() {
    }

    @Override
    public void convert(BsonBinary value, StrictJsonWriter writer) {
        writer.writeRaw(String.format("new BinData(%s, \"%s\")", value.getType() & 0xFF, Base64.getEncoder().encodeToString(value.getData())));
    }
}

