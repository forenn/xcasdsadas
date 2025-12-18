/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.raw;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.Persistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Stream;
import lombok.NonNull;

public abstract class RawPersistence
implements Persistence<String> {
    private final PersistencePath basePath;
    private final Map<String, PersistenceCollection> knownCollections = new ConcurrentHashMap<String, PersistenceCollection>();
    private final Map<String, Set<IndexProperty>> knownIndexes = new ConcurrentHashMap<String, Set<IndexProperty>>();
    private final boolean canReadByProperty;
    private final boolean emulatedIndexes;
    private final boolean nativeIndexes;
    private boolean useStringSearch;
    private boolean autoFlush;

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.knownCollections.put(collection.getValue(), collection);
        this.knownIndexes.put(collection.getValue(), collection.getIndexes());
    }

    @Override
    public long fixIndexes(PersistenceCollection collection) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public void flush() {
    }

    @Override
    public boolean updateIndex(PersistenceCollection collection, PersistencePath path, IndexProperty property, String identity) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public boolean updateIndex(PersistenceCollection collection, PersistencePath path, String entity) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public boolean updateIndex(PersistenceCollection collection, PersistencePath path) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public boolean dropIndex(PersistenceCollection collection, PersistencePath path, IndexProperty property) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public boolean dropIndex(PersistenceCollection collection, PersistencePath path) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public boolean dropIndex(PersistenceCollection collection, IndexProperty property) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public Set<PersistencePath> findMissingIndexes(PersistenceCollection collection, Set<IndexProperty> indexProperties) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public Stream<PersistenceEntity<String>> readByProperty(PersistenceCollection collection, PersistencePath property, Object propertyValue) {
        throw new RuntimeException("not implemented yet");
    }

    @Override
    public String readOrEmpty(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.read(collection, path).orElse("");
    }

    @Override
    public Map<PersistencePath, String> readOrEmpty(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        LinkedHashMap<PersistencePath, String> map = new LinkedHashMap<PersistencePath, String>();
        Map data = this.read(collection, paths);
        for (PersistencePath path : paths) {
            map.put(path, data.getOrDefault(path, ""));
        }
        return map;
    }

    @Override
    public long write(@NonNull PersistenceCollection collection, @NonNull Map<PersistencePath, String> entities) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (entities == null) {
            throw new NullPointerException("entities is marked non-null but is null");
        }
        return entities.entrySet().stream().map(entry -> this.write(collection, (PersistencePath)entry.getKey(), (String)entry.getValue())).filter(Predicate.isEqual(true)).count();
    }

    public void checkCollectionRegistered(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (this.getKnownCollections().containsKey(collection.getValue())) {
            return;
        }
        throw new IllegalArgumentException("cannot use unregistered collection: " + collection);
    }

    public PersistencePath toFullPath(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        return this.getBasePath().sub(collection).sub(this.convertPath(path));
    }

    public PersistencePath convertPath(@NonNull PersistencePath path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return path;
    }

    public boolean isIndexed(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        Set<IndexProperty> collectionIndexes = this.getKnownIndexes().get(collection.getValue());
        if (collectionIndexes == null) {
            return false;
        }
        IndexProperty indexProperty = IndexProperty.of(path.getValue());
        return collectionIndexes.contains(indexProperty);
    }

    public boolean canUseToString(Object value) {
        return value instanceof String || value instanceof Integer || value instanceof UUID;
    }

    public RawPersistence(PersistencePath basePath, boolean canReadByProperty, boolean emulatedIndexes, boolean nativeIndexes, boolean useStringSearch, boolean autoFlush) {
        this.basePath = basePath;
        this.canReadByProperty = canReadByProperty;
        this.emulatedIndexes = emulatedIndexes;
        this.nativeIndexes = nativeIndexes;
        this.useStringSearch = useStringSearch;
        this.autoFlush = autoFlush;
    }

    @Override
    public PersistencePath getBasePath() {
        return this.basePath;
    }

    public Map<String, PersistenceCollection> getKnownCollections() {
        return this.knownCollections;
    }

    public Map<String, Set<IndexProperty>> getKnownIndexes() {
        return this.knownIndexes;
    }

    public boolean isCanReadByProperty() {
        return this.canReadByProperty;
    }

    public boolean isEmulatedIndexes() {
        return this.emulatedIndexes;
    }

    public boolean isNativeIndexes() {
        return this.nativeIndexes;
    }

    public boolean isUseStringSearch() {
        return this.useStringSearch;
    }

    public void setUseStringSearch(boolean useStringSearch) {
        this.useStringSearch = useStringSearch;
    }

    public boolean isAutoFlush() {
        return this.autoFlush;
    }

    @Override
    public void setAutoFlush(boolean autoFlush) {
        this.autoFlush = autoFlush;
    }
}

