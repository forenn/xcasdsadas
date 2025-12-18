/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.diagnostics;

import cc.dreamcode.witch.libs.org.bson.diagnostics.Logger;

class NoOpLogger
implements Logger {
    private final String name;

    NoOpLogger(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }
}

