/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.raw;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.RawPersistence;
import java.util.Collections;
import java.util.Set;
import lombok.NonNull;

public abstract class NativeRawPersistence
extends RawPersistence {
    public NativeRawPersistence(PersistencePath basePath, boolean canReadByProperty, boolean emulatedIndexes, boolean nativeIndexes, boolean useStringSearch, boolean autoFlush) {
        super(basePath, canReadByProperty, emulatedIndexes, nativeIndexes, useStringSearch, autoFlush);
    }

    @Override
    public boolean updateIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property, String identity) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return false;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return false;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return false;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull IndexProperty property) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return false;
    }

    @Override
    public Set<PersistencePath> findMissingIndexes(@NonNull PersistenceCollection collection, @NonNull Set<IndexProperty> indexProperties) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (indexProperties == null) {
            throw new NullPointerException("indexProperties is marked non-null but is null");
        }
        return Collections.emptySet();
    }
}

