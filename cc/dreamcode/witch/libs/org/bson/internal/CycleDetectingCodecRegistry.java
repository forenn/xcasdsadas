/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.internal;

import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.internal.ChildCodecRegistry;

interface CycleDetectingCodecRegistry
extends CodecRegistry {
    public <T> Codec<T> get(ChildCodecRegistry<T> var1);
}

