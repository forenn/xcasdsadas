/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson;

import cc.dreamcode.witch.libs.com.google.gson.TypeAdapter;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.format.TextDecoration;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson.IndexedSerializer;

final class TextDecorationSerializer {
    static final TypeAdapter<TextDecoration> INSTANCE = IndexedSerializer.strict("text decoration", TextDecoration.NAMES);

    private TextDecorationSerializer() {
    }
}

