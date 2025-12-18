/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.json.StrictJsonWriter;

public interface Converter<T> {
    public void convert(T var1, StrictJsonWriter var2);
}

