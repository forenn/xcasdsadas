/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.migrate;

import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.migrate.view.RawConfigView;
import lombok.NonNull;

@FunctionalInterface
public interface ConfigMigration {
    public boolean migrate(@NonNull OkaeriConfig var1, @NonNull RawConfigView var2);
}

