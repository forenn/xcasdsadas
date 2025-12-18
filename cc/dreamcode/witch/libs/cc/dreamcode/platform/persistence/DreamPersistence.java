/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;

public interface DreamPersistence {
    default public OkaeriSerdesPack getPersistenceSerdesPack() {
        return registry -> {};
    }
}

