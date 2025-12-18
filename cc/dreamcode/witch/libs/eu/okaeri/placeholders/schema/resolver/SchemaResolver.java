/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.placeholders.schema.resolver;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageField;

public interface SchemaResolver {
    public boolean supports(Class<?> var1);

    public String resolve(Object var1, MessageField var2);

    public String resolve(Object var1);
}

