/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver;

import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

interface MappableResolver {
    public boolean contributeToMap(@NotNull Map<String, Tag> var1);
}

