/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.Converter;
import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

class ShellDateTimeConverter
implements Converter<Long> {
    ShellDateTimeConverter() {
    }

    @Override
    public void convert(Long value, StrictJsonWriter writer) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        if (value >= -59014396800000L && value <= 253399536000000L) {
            writer.writeRaw(String.format("ISODate(\"%s\")", dateFormat.format(new Date(value))));
        } else {
            writer.writeRaw(String.format("new Date(%d)", value));
        }
    }
}

