/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence;

import lombok.Generated;

public enum StorageType {
    FLAT("FLAT"),
    MYSQL("MySQL"),
    H2("H2"),
    MONGO("MongoDB");

    private final String name;

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    private StorageType(String name) {
        this.name = name;
    }
}

