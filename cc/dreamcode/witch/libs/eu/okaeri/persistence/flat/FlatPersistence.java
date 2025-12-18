/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.flat;

import cc.dreamcode.witch.libs.eu.okaeri.configs.ConfigManager;
import cc.dreamcode.witch.libs.eu.okaeri.configs.configurer.InMemoryConfigurer;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ConfigurerProvider;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.InMemoryIndex;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.RawPersistence;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.NonNull;

public class FlatPersistence
extends RawPersistence {
    private static final boolean DEBUG = Boolean.parseBoolean(System.getProperty("okaeri.platform.debug", "false"));
    private static final Logger LOGGER = Logger.getLogger(FlatPersistence.class.getSimpleName());
    private final Function<Path, String> fileToKeyMapper = path -> {
        String name = path.getFileName().toString();
        return name.substring(0, name.length() - this.getFileSuffix().length());
    };
    private final Map<String, Map<String, InMemoryIndex>> indexMap = new ConcurrentHashMap<String, Map<String, InMemoryIndex>>();
    private final PersistencePath basePath;
    private final String fileSuffix;
    private final ConfigurerProvider indexProvider;
    private boolean saveIndex;

    public FlatPersistence(@NonNull File basePath, @NonNull String fileSuffix) {
        this(basePath, fileSuffix, InMemoryConfigurer::new, false);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (fileSuffix == null) {
            throw new NullPointerException("fileSuffix is marked non-null but is null");
        }
    }

    public FlatPersistence(@NonNull File basePath, @NonNull String fileSuffix, @NonNull ConfigurerProvider indexProvider) {
        this(basePath, fileSuffix, indexProvider, true);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (fileSuffix == null) {
            throw new NullPointerException("fileSuffix is marked non-null but is null");
        }
        if (indexProvider == null) {
            throw new NullPointerException("indexProvider is marked non-null but is null");
        }
    }

    public FlatPersistence(@NonNull File basePath, @NonNull String fileSuffix, @NonNull ConfigurerProvider indexProvider, boolean saveIndex) {
        super(PersistencePath.of(basePath), true, true, false, true, true);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (fileSuffix == null) {
            throw new NullPointerException("fileSuffix is marked non-null but is null");
        }
        if (indexProvider == null) {
            throw new NullPointerException("indexProvider is marked non-null but is null");
        }
        this.basePath = PersistencePath.of(basePath);
        this.fileSuffix = fileSuffix;
        this.indexProvider = indexProvider;
        this.saveIndex = saveIndex;
    }

    @Override
    public void flush() {
        if (!this.isSaveIndex()) {
            return;
        }
        this.indexMap.forEach((collection, indexes) -> indexes.values().forEach(Document::save));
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
        InMemoryIndex flatIndex = this.indexMap.get(collection.getValue()).get(property.getValue());
        if (flatIndex == null) {
            throw new IllegalArgumentException("non-indexed property used: " + property);
        }
        String currentValue = flatIndex.getKeyToValue().remove(path.getValue());
        if (currentValue != null) {
            flatIndex.getValueToKeys().get(currentValue).remove(path.getValue());
        }
        Set keys = flatIndex.getValueToKeys().computeIfAbsent(identity, s -> new HashSet());
        boolean changed = keys.add(path.getValue());
        boolean bl = changed = flatIndex.getKeyToValue().put(path.getValue(), identity) != null || changed;
        if (this.isSaveIndex() && this.isAutoFlush()) {
            flatIndex.save();
        }
        return changed;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property) {
        boolean changed;
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        InMemoryIndex flatIndex = this.indexMap.get(collection.getValue()).get(property.getValue());
        if (flatIndex == null) {
            throw new IllegalArgumentException("non-indexed property used: " + property);
        }
        String currentValue = flatIndex.getKeyToValue().remove(path.getValue());
        boolean bl = changed = currentValue != null && flatIndex.getValueToKeys().get(currentValue).remove(path.getValue());
        if (this.isSaveIndex() && this.isAutoFlush()) {
            flatIndex.save();
        }
        return changed;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.getKnownIndexes().getOrDefault(collection.getValue(), Collections.emptySet()).stream().map(index -> this.dropIndex(collection, path, (IndexProperty)index)).anyMatch(Predicate.isEqual(true));
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull IndexProperty property) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        InMemoryIndex flatIndex = this.indexMap.get(collection.getValue()).remove(property.getValue());
        return flatIndex != null && Files.deleteIfExists(flatIndex.getBindFile());
    }

    @Override
    public Set<PersistencePath> findMissingIndexes(@NonNull PersistenceCollection collection, @NonNull Set<IndexProperty> indexProperties) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (indexProperties == null) {
            throw new NullPointerException("indexProperties is marked non-null but is null");
        }
        Map<String, InMemoryIndex> collectionIndexes = this.indexMap.get(collection.getValue());
        if (collectionIndexes.isEmpty()) {
            return Collections.emptySet();
        }
        Path collectionFile = this.getBasePath().sub(collection).toPath();
        return this.scanCollection(collectionFile).map(this.fileToKeyMapper).map(key -> collectionIndexes.values().stream().allMatch(flatIndex -> flatIndex.getKeyToValue().containsKey(key)) ? null : PersistencePath.of(key)).filter(Objects::nonNull).collect(Collectors.toSet());
    }

    @Override
    public Stream<PersistenceEntity<String>> readByProperty(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, @NonNull Object propertyValue) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        if (propertyValue == null) {
            throw new NullPointerException("propertyValue is marked non-null but is null");
        }
        if (!this.canUseToString(propertyValue)) {
            return this.streamAll(collection);
        }
        InMemoryIndex flatIndex = this.indexMap.get(collection.getValue()).get(property.getValue());
        if (flatIndex == null) {
            return this.streamAll(collection);
        }
        Set<String> keys = flatIndex.getValueToKeys().get(String.valueOf(propertyValue));
        if (keys == null || keys.isEmpty()) {
            return Stream.of(new PersistenceEntity[0]);
        }
        return new ArrayList<String>(keys).stream().map(key -> {
            PersistencePath path = PersistencePath.of(key);
            return this.read(collection, path).map(data -> new PersistenceEntity<String>(path, (String)data)).orElseGet(() -> {
                this.dropIndex(collection, path);
                return null;
            });
        }).filter(Objects::nonNull);
    }

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        PersistencePath collectionPath = this.getBasePath().sub(collection);
        File collectionFile = collectionPath.toFile();
        collectionFile.mkdirs();
        Map indexes = this.indexMap.computeIfAbsent(collection.getValue(), col -> new ConcurrentHashMap());
        for (IndexProperty index : collection.getIndexes()) {
            InMemoryIndex flatIndex = ConfigManager.create(InMemoryIndex.class);
            flatIndex.setConfigurer(this.indexProvider.get());
            Path path = collectionPath.append("_").append(index.toSafeFileName()).append(".index").toPath();
            flatIndex.withBindFile(path);
            if (this.isSaveIndex() && Files.exists(path, new LinkOption[0])) {
                flatIndex.load(path);
            }
            indexes.put(index.getValue(), flatIndex);
        }
        super.registerCollection(collection);
    }

    @Override
    public Optional<String> read(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        File file = this.toFullPath(collection, path).toFile();
        return file.exists() ? Optional.ofNullable(this.fileToString(file)) : Optional.empty();
    }

    @Override
    public Map<PersistencePath, String> read(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return paths.stream().distinct().map(path -> new PersistenceEntity<String>((PersistencePath)path, this.read(collection, (PersistencePath)path).orElse(null))).filter(entity -> entity.getValue() != null).collect(Collectors.toMap(PersistenceEntity::getPath, PersistenceEntity::getValue));
    }

    @Override
    public Map<PersistencePath, String> readOrEmpty(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return paths.stream().distinct().collect(Collectors.toMap(path -> path, path -> this.readOrEmpty(collection, (PersistencePath)path)));
    }

    @Override
    public Map<PersistencePath, String> readAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.streamAll(collection).collect(Collectors.toMap(PersistenceEntity::getPath, PersistenceEntity::getValue));
    }

    @Override
    public Stream<PersistenceEntity<String>> streamAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        Path collectionFile = this.getBasePath().sub(collection).toPath();
        return this.scanCollection(collectionFile).map(path -> {
            PersistencePath persistencePath = PersistencePath.of(this.fileToKeyMapper.apply((Path)path));
            return new PersistenceEntity<String>(persistencePath, this.fileToString(path.toFile()));
        });
    }

    @Override
    public long count(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        Path collectionFile = this.getBasePath().sub(collection).toPath();
        return this.scanCollection(collectionFile).count();
    }

    @Override
    public boolean exists(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        return this.toFullPath(collection, path).toFile().exists();
    }

    @Override
    public boolean write(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull String raw) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (raw == null) {
            throw new NullPointerException("raw is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        File file = this.toFullPath(collection, path).toFile();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        this.writeToFile(file, raw);
        return true;
    }

    @Override
    public PersistencePath convertPath(@NonNull PersistencePath path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return path.append(this.fileSuffix);
    }

    @Override
    public boolean delete(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        Set<IndexProperty> collectionIndexes = this.getKnownIndexes().get(collection.getValue());
        if (collectionIndexes != null) {
            collectionIndexes.forEach(index -> this.dropIndex(collection, path));
        }
        return this.toFullPath(collection, path).toFile().delete();
    }

    @Override
    public long delete(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return paths.stream().map(path -> this.delete(collection, (PersistencePath)path)).filter(Predicate.isEqual(true)).count();
    }

    @Override
    public boolean deleteAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        File collectionFile = this.getBasePath().sub(collection).toFile();
        this.checkCollectionRegistered(collection);
        Set<IndexProperty> collectionIndexes = this.getKnownIndexes().get(collection.getValue());
        if (collectionIndexes != null) {
            collectionIndexes.forEach(index -> this.dropIndex(collection, (IndexProperty)index));
        }
        return collectionFile.exists() && this.delete(collectionFile) > 0L;
    }

    @Override
    public long deleteAll() {
        File[] files = this.getBasePath().toFile().listFiles();
        if (files == null) {
            return 0L;
        }
        return Arrays.stream(files).filter(file -> this.getKnownCollections().keySet().contains(file.getName())).map(this::delete).filter(deleted -> deleted > 0L).count();
    }

    @Override
    public void close() throws IOException {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private long delete(@NonNull File file) {
        long l;
        block7: {
            if (file == null) {
                throw new NullPointerException("file is marked non-null but is null");
            }
            Stream<Path> walk = Files.walk(file.toPath(), new FileVisitOption[0]);
            try {
                l = walk.sorted(Comparator.reverseOrder()).map(Path::toFile).map(File::delete).filter(Predicate.isEqual(true)).count();
                if (Collections.singletonList(walk).get(0) == null) break block7;
            } catch (Throwable throwable) {
                if (Collections.singletonList(walk).get(0) != null) {
                    walk.close();
                }
                throw throwable;
            }
            walk.close();
        }
        return l;
    }

    private Stream<Path> scanCollection(@NonNull Path collectionFile) {
        if (collectionFile == null) {
            throw new NullPointerException("collectionFile is marked non-null but is null");
        }
        return Files.list(collectionFile).filter(path -> {
            boolean endsWithSuffix = path.toString().endsWith(this.getFileSuffix());
            if (DEBUG && !endsWithSuffix) {
                LOGGER.log(Level.WARNING, "Possibly bogus file found in " + collectionFile + ": " + path + " (not ending with '" + this.getFileSuffix() + "')");
            }
            return endsWithSuffix;
        });
    }

    private String fileToString(File file) {
        try {
            return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            if (DEBUG) {
                LOGGER.log(Level.WARNING, "Returning empty data for " + file, exception);
            }
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void writeToFile(File file, String text) {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        try {
            writer.write(text);
        } finally {
            if (Collections.singletonList(writer).get(0) != null) {
                writer.close();
            }
        }
    }

    @Override
    public PersistencePath getBasePath() {
        return this.basePath;
    }

    public String getFileSuffix() {
        return this.fileSuffix;
    }

    public ConfigurerProvider getIndexProvider() {
        return this.indexProvider;
    }

    public boolean isSaveIndex() {
        return this.saveIndex;
    }

    public void setSaveIndex(boolean saveIndex) {
        this.saveIndex = saveIndex;
    }

    private class Pair<L, R> {
        private L left;
        private R right;

        public L getLeft() {
            return this.left;
        }

        public R getRight() {
            return this.right;
        }

        public void setLeft(L left) {
            this.left = left;
        }

        public void setRight(R right) {
            this.right = right;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Pair)) {
                return false;
            }
            Pair other = (Pair)o;
            if (!other.canEqual(this)) {
                return false;
            }
            L this$left = this.getLeft();
            L other$left = other.getLeft();
            if (this$left == null ? other$left != null : !this$left.equals(other$left)) {
                return false;
            }
            R this$right = this.getRight();
            R other$right = other.getRight();
            return !(this$right == null ? other$right != null : !this$right.equals(other$right));
        }

        protected boolean canEqual(Object other) {
            return other instanceof Pair;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            L $left = this.getLeft();
            result = result * 59 + ($left == null ? 43 : $left.hashCode());
            R $right = this.getRight();
            result = result * 59 + ($right == null ? 43 : $right.hashCode());
            return result;
        }

        public String toString() {
            return "FlatPersistence.Pair(left=" + this.getLeft() + ", right=" + this.getRight() + ")";
        }

        public Pair(L left, R right) {
            this.left = left;
            this.right = right;
        }
    }
}

