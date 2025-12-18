/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.BsonRegularExpression;
import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

class ShellRegularExpressionConverter
implements Converter<BsonRegularExpression> {
    ShellRegularExpressionConverter() {
    }

    @Override
    public void convert(BsonRegularExpression value, StrictJsonWriter writer) {
        String escaped = value.getPattern().equals("") ? "(?:)" : value.getPattern().replace("/", "\\/");
        writer.writeRaw("/" + escaped + "/" + value.getOptions());
    }
}

