/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.standard;

import cc.dreamcode.witch.libs.net.kyori.adventure.text.format.Style;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.Context;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.ParsingException;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class InsertionTag {
    private static final String INSERTION = "insert";
    static final TagResolver RESOLVER = SerializableResolver.claimingStyle("insert", InsertionTag::create, StyleClaim.claim("insert", Style::insertion, InsertionTag::emit));

    private InsertionTag() {
    }

    static Tag create(ArgumentQueue args, Context ctx) throws ParsingException {
        String insertion = args.popOr("A value is required to produce an insertion component").value();
        return Tag.styling(b -> b.insertion(insertion));
    }

    static void emit(String insertion, TokenEmitter emitter) {
        emitter.tag(INSERTION).argument(insertion);
    }
}

