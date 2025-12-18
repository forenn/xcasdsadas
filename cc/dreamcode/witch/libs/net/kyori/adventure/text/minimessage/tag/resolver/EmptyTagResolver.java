/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver;

import cc.dreamcode.witch.libs.net.kyori.adventure.text.Component;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.Context;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.ClaimConsumer;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.MappableResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class EmptyTagResolver
implements TagResolver,
MappableResolver,
SerializableResolver {
    static final EmptyTagResolver INSTANCE = new EmptyTagResolver();

    private EmptyTagResolver() {
    }

    @Override
    @Nullable
    public Tag resolve(@NotNull String name, @NotNull ArgumentQueue arguments, @NotNull Context ctx) {
        return null;
    }

    @Override
    public boolean has(@NotNull String name) {
        return false;
    }

    @Override
    public boolean contributeToMap(@NotNull Map<String, Tag> map) {
        return true;
    }

    @Override
    public void handle(@NotNull Component serializable, @NotNull ClaimConsumer consumer) {
    }
}

