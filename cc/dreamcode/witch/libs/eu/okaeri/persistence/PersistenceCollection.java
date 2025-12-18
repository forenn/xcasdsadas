/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation.DocumentCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation.DocumentIndex;
import java.util.HashSet;
import java.util.Set;
import lombok.NonNull;

public class PersistenceCollection
extends PersistencePath {
    private int keyLength;
    private boolean autofixIndexes = true;
    private Set<IndexProperty> indexes = new HashSet<IndexProperty>();

    private PersistenceCollection(@NonNull String value, int keyLength) {
        super(value);
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.keyLength = keyLength;
    }

    public static PersistenceCollection of(@NonNull Class<?> clazz) {
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        DocumentCollection collection = clazz.getAnnotation(DocumentCollection.class);
        if (collection == null) {
            throw new IllegalArgumentException(clazz + " is not annotated with @DocumentCollection");
        }
        PersistenceCollection out = PersistenceCollection.of(collection.path(), collection.keyLength());
        for (DocumentIndex index : collection.indexes()) {
            out.index(IndexProperty.parse(index.path()).maxLength(index.maxLength()));
        }
        return out.autofixIndexes(collection.autofixIndexes());
    }

    public static PersistenceCollection of(@NonNull String path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return new PersistenceCollection(path, 255);
    }

    public static PersistenceCollection of(@NonNull String path, int keyLength) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return PersistenceCollection.of(path).keyLength(keyLength);
    }

    public PersistenceCollection keyLength(int keyLength) {
        if (keyLength < 1 || keyLength > 255) {
            throw new IllegalArgumentException("key length should be between 1 and 255");
        }
        this.keyLength = keyLength;
        return this;
    }

    public PersistenceCollection index(@NonNull IndexProperty indexProperty) {
        if (indexProperty == null) {
            throw new NullPointerException("indexProperty is marked non-null but is null");
        }
        this.indexes.add(indexProperty);
        return this;
    }

    public PersistenceCollection autofixIndexes(boolean autofixIndexes) {
        this.autofixIndexes = autofixIndexes;
        return this;
    }

    public int getMaxIndexIdentityLength() {
        return this.indexes.stream().mapToInt(IndexProperty::getMaxLength).max().orElse(255);
    }

    public int getMaxIndexPropertyLength() {
        return this.indexes.stream().mapToInt(index -> index.getValue().length()).max().orElse(255);
    }

    public int getKeyLength() {
        return this.keyLength;
    }

    public boolean isAutofixIndexes() {
        return this.autofixIndexes;
    }

    public Set<IndexProperty> getIndexes() {
        return this.indexes;
    }

    @Override
    public String toString() {
        return "PersistenceCollection(super=" + super.toString() + ", keyLength=" + this.getKeyLength() + ", autofixIndexes=" + this.isAutofixIndexes() + ", indexes=" + this.getIndexes() + ")";
    }
}

