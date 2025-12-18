/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson;

import cc.dreamcode.witch.libs.com.google.gson.TypeAdapter;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.event.ClickEvent;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson.IndexedSerializer;

final class ClickEventActionSerializer {
    static final TypeAdapter<ClickEvent.Action> INSTANCE = IndexedSerializer.lenient("click action", ClickEvent.Action.NAMES);

    private ClickEventActionSerializer() {
    }
}

