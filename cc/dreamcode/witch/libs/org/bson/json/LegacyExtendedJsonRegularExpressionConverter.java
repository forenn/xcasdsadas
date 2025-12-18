/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonRegularExpression;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class LegacyExtendedJsonRegularExpressionConverter
implements Converter<BsonRegularExpression> {
    LegacyExtendedJsonRegularExpressionConverter() {
    }

    @Override
    public void convert(BsonRegularExpression value, StrictJsonWriter writer) {
        writer.writeStartObject();
        writer.writeString("$regex", value.getPattern());
        writer.writeString("$options", value.getOptions());
        writer.writeEndObject();
    }
}

