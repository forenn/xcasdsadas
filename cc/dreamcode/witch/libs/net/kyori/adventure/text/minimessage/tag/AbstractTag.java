/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag;

import cc.dreamcode.witch.libs.net.kyori.adventure.internal.Internals;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import cc.dreamcode.witch.libs.net.kyori.examination.Examinable;

abstract class AbstractTag
implements Tag,
Examinable {
    AbstractTag() {
    }

    public final String toString() {
        return Internals.toString(this);
    }
}

