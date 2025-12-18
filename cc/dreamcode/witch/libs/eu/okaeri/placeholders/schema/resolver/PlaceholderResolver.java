/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.jetbrains.annotations.Nullable
 */
package cc.dreamcode.witch.libs.eu.okaeri.placeholders.schema.resolver;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.context.PlaceholderContext;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageFieldAccessor;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public interface PlaceholderResolver<T> {
    public Object resolve(@NonNull T var1, @NonNull MessageFieldAccessor var2, @Nullable PlaceholderContext var3);
}

