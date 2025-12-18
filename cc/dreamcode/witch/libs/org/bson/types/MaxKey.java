/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.types;

import java.io.Serializable;

public final class MaxKey
implements Serializable {
    private static final long serialVersionUID = 5123414776151687185L;

    public boolean equals(Object o) {
        return o instanceof MaxKey;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "MaxKey";
    }
}

