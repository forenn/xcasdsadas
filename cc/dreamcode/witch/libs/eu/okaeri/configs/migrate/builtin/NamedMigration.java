/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.migrate.builtin;

import cc.dreamcode.witch.libs.eu.okaeri.configs.migrate.ConfigMigration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.migrate.builtin.special.SimpleMultiMigration;

public class NamedMigration
extends SimpleMultiMigration {
    private final String description;

    public NamedMigration(String description, ConfigMigration ... migrations) {
        super(migrations);
        this.description = description;
    }

    @Override
    public String toString() {
        return "NamedMigration(description=" + this.getDescription() + ")";
    }

    public String getDescription() {
        return this.description;
    }
}

