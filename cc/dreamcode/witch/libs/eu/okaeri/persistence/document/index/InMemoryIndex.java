/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryIndex
extends Document {
    private ConcurrentHashMap<String, String> keyToValue = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Set<String>> valueToKeys = new ConcurrentHashMap();

    public ConcurrentHashMap<String, String> getKeyToValue() {
        return this.keyToValue;
    }

    public ConcurrentHashMap<String, Set<String>> getValueToKeys() {
        return this.valueToKeys;
    }
}

