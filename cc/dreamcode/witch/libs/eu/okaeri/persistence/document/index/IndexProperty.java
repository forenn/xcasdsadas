/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import lombok.NonNull;

public class IndexProperty
extends PersistencePath {
    private int maxLength;

    private IndexProperty(@NonNull String value, int maxLength) {
        super(value);
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.maxLength = maxLength;
    }

    public static IndexProperty of(@NonNull String path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return new IndexProperty(path, 255);
    }

    public static IndexProperty of(@NonNull String path, int maxLength) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return IndexProperty.of(path).maxLength(maxLength);
    }

    public static IndexProperty parse(@NonNull String source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        return IndexProperty.of(source.replace(".", ":"));
    }

    @Override
    public IndexProperty sub(@NonNull String sub) {
        if (sub == null) {
            throw new NullPointerException("sub is marked non-null but is null");
        }
        return IndexProperty.of(super.sub(sub).getValue(), this.maxLength);
    }

    public IndexProperty maxLength(int maxLength) {
        if (maxLength < 1 || maxLength > 255) {
            throw new IllegalArgumentException("max length should be between 1 and 255");
        }
        this.maxLength = maxLength;
        return this;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    @Override
    public String toString() {
        return "IndexProperty(super=" + super.toString() + ", maxLength=" + this.getMaxLength() + ")";
    }
}

