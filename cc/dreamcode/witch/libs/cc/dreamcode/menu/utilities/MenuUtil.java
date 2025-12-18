/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.utilities;

import lombok.Generated;

public final class MenuUtil {
    public static int countSlot(int x, int z) {
        return (x - 1) * 9 + (z - 1);
    }

    @Generated
    private MenuUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

