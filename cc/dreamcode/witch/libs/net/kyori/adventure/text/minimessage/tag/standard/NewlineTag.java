/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.standard;

import cc.dreamcode.witch.libs.net.kyori.adventure.text.Component;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.Context;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.ParsingException;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import org.jetbrains.annotations.Nullable;

final class NewlineTag {
    private static final String BR = "br";
    private static final String NEWLINE = "newline";
    static final TagResolver RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("newline", "br"), NewlineTag::create, NewlineTag::claimComponent);

    private NewlineTag() {
    }

    static Tag create(ArgumentQueue args, Context ctx) throws ParsingException {
        return Tag.selfClosingInserting(Component.newline());
    }

    @Nullable
    static Emitable claimComponent(Component input) {
        if (Component.newline().equals(input)) {
            return emit -> emit.selfClosingTag(BR);
        }
        return null;
    }
}

