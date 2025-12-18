/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.FieldParams;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageField;
import java.util.Locale;

public interface MessageFieldAccessor {
    public Locale locale();

    public FieldParams params();

    public MessageField unsafe();
}

