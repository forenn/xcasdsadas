/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document;

import cc.dreamcode.witch.libs.eu.okaeri.configs.ConfigManager;
import cc.dreamcode.witch.libs.eu.okaeri.configs.configurer.Configurer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesRegistry;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.SerdesCommons;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StandardSerdes;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.Persistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ConfigurerProvider;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref.EagerRefSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref.LazyRefSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.RawPersistence;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.NonNull;

public class DocumentPersistence
implements Persistence<Document> {
    private static final Logger LOGGER = Logger.getLogger(DocumentPersistence.class.getSimpleName());
    protected final ConfigurerProvider configurerProvider;
    protected final OkaeriSerdesPack[] serdesPacks;
    protected RawPersistence read;
    protected RawPersistence write;
    protected SerdesRegistry serdesRegistry;
    protected Configurer simplifier;

    public DocumentPersistence(@NonNull ConfigurerProvider configurerProvider, @NonNull OkaeriSerdesPack ... serdesPacks) {
        if (configurerProvider == null) {
            throw new NullPointerException("configurerProvider is marked non-null but is null");
        }
        if (serdesPacks == null) {
            throw new NullPointerException("serdesPacks is marked non-null but is null");
        }
        this.configurerProvider = configurerProvider;
        this.serdesPacks = serdesPacks;
        this.serdesRegistry = new SerdesRegistry();
        Stream.concat(Stream.of(new StandardSerdes(), new SerdesCommons()), Stream.of(this.serdesPacks)).forEach(pack -> pack.register(this.serdesRegistry));
        this.serdesRegistry.register(new LazyRefSerializer(this));
        this.serdesRegistry.register(new EagerRefSerializer(this));
        this.simplifier = configurerProvider.get();
        this.simplifier.setRegistry(this.serdesRegistry);
    }

    public DocumentPersistence(@NonNull RawPersistence readPersistence, @NonNull RawPersistence writePersistence, @NonNull ConfigurerProvider configurerProvider, @NonNull OkaeriSerdesPack ... serdesPacks) {
        this(configurerProvider, serdesPacks);
        if (readPersistence == null) {
            throw new NullPointerException("readPersistence is marked non-null but is null");
        }
        if (writePersistence == null) {
            throw new NullPointerException("writePersistence is marked non-null but is null");
        }
        if (configurerProvider == null) {
            throw new NullPointerException("configurerProvider is marked non-null but is null");
        }
        if (serdesPacks == null) {
            throw new NullPointerException("serdesPacks is marked non-null but is null");
        }
        this.read = readPersistence;
        this.write = writePersistence;
    }

    public DocumentPersistence(@NonNull RawPersistence rawPersistence, @NonNull ConfigurerProvider configurerProvider, @NonNull OkaeriSerdesPack ... serdesPacks) {
        this(rawPersistence, rawPersistence, configurerProvider, serdesPacks);
        if (rawPersistence == null) {
            throw new NullPointerException("rawPersistence is marked non-null but is null");
        }
        if (configurerProvider == null) {
            throw new NullPointerException("configurerProvider is marked non-null but is null");
        }
        if (serdesPacks == null) {
            throw new NullPointerException("serdesPacks is marked non-null but is null");
        }
    }

    public RawPersistence getRead() {
        if (this.read == null) {
            throw new IllegalArgumentException("This persistence instance does not provide raw access.");
        }
        return this.read;
    }

    public RawPersistence getWrite() {
        if (this.write == null) {
            throw new IllegalArgumentException("This persistence instance does not provide raw access.");
        }
        return this.write;
    }

    @Deprecated
    public RawPersistence getRaw() {
        if (!this.getRead().equals(this.getWrite())) {
            throw new IllegalArgumentException("Cannot use #getRaw() with DocumentPersistence using separate instances for read and write");
        }
        return this.getRead();
    }

    @Override
    public void setAutoFlush(boolean state) {
        this.getWrite().setAutoFlush(state);
    }

    @Override
    public void flush() {
        this.getWrite().flush();
    }

    @Override
    public PersistencePath getBasePath() {
        if (!this.getRead().getBasePath().equals(this.getWrite().getBasePath())) {
            throw new IllegalArgumentException("Cannot use #getBasePath() with DocumentPersistence using different paths for read and write");
        }
        return this.getWrite().getBasePath();
    }

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.getRead().registerCollection(collection);
        if (!this.getRead().equals(this.getWrite())) {
            this.getWrite().registerCollection(collection);
        }
        if (!collection.isAutofixIndexes()) {
            return;
        }
        this.fixIndexes(collection);
    }

    @Override
    public long fixIndexes(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (!this.getWrite().isEmulatedIndexes()) {
            return 0L;
        }
        Set indexes = this.getRead().getKnownIndexes().getOrDefault(collection.getValue(), new HashSet());
        Set<PersistencePath> withMissingIndexes = this.findMissingIndexes(collection, indexes);
        if (withMissingIndexes.isEmpty()) {
            return 0L;
        }
        int total = withMissingIndexes.size();
        long start = System.currentTimeMillis();
        long lastInfo = System.currentTimeMillis();
        int updated = 0;
        LOGGER.warning("[" + this.getBasePath().sub(collection).getValue() + "] Found " + total + " entries with missing indexes, updating..");
        this.setAutoFlush(false);
        for (PersistencePath key : withMissingIndexes) {
            this.updateIndex(collection, key);
            ++updated;
            if (System.currentTimeMillis() - lastInfo <= 5000L) continue;
            int percent = (int)((double)updated / (double)total * 100.0);
            LOGGER.warning("[" + this.getBasePath().sub(collection).getValue() + "] " + updated + " already done (" + percent + "%)");
            lastInfo = System.currentTimeMillis();
        }
        this.setAutoFlush(true);
        this.flush();
        LOGGER.warning("[" + this.getBasePath().sub(collection).getValue() + "] Finished creating indexes! (took: " + (System.currentTimeMillis() - start) + " ms)");
        return updated;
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
        return this.getWrite().isEmulatedIndexes() && this.getWrite().updateIndex(collection, path, property, identity);
    }

    @Override
    public boolean updateIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull Document document) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (document == null) {
            throw new NullPointerException("document is marked non-null but is null");
        }
        if (!this.getWrite().isEmulatedIndexes()) {
            return false;
        }
        Set<IndexProperty> collectionIndexes = this.getRead().getKnownIndexes().get(collection.getValue());
        if (collectionIndexes == null) {
            return false;
        }
        Map<String, Object> documentMap = document.asMap(this.simplifier, true);
        int changes = 0;
        for (IndexProperty index : collectionIndexes) {
            Object value = this.extractValue(documentMap, index.toParts());
            if (value != null && !this.getWrite().canUseToString(value)) {
                throw new RuntimeException("cannot transform " + value + " to index as string");
            }
            boolean changed = this.updateIndex(collection, path, index, value == null ? null : String.valueOf(value));
            if (!changed) continue;
            ++changes;
        }
        return changes > 0;
    }

    @Override
    public boolean updateIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (!this.getWrite().isEmulatedIndexes()) {
            return false;
        }
        Optional<Document> document = this.read(collection, path);
        return document.map(value -> this.updateIndex(collection, path, (Document)value)).isPresent();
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
        return this.getWrite().isEmulatedIndexes() && this.getWrite().dropIndex(collection, path, property);
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.getWrite().isEmulatedIndexes() && this.getWrite().dropIndex(collection, path);
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull IndexProperty property) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return this.getWrite().isEmulatedIndexes() && this.getWrite().dropIndex(collection, property);
    }

    @Override
    public Set<PersistencePath> findMissingIndexes(@NonNull PersistenceCollection collection, @NonNull Set<IndexProperty> indexProperties) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (indexProperties == null) {
            throw new NullPointerException("indexProperties is marked non-null but is null");
        }
        return this.getWrite().findMissingIndexes(collection, indexProperties);
    }

    @Override
    public Document readOrEmpty(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.read(collection, path).orElse(this.createDocument(collection, path));
    }

    @Override
    public Optional<Document> read(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        Optional data = this.getRead().read(collection, path);
        if (!data.isPresent()) {
            return Optional.empty();
        }
        Document document = this.createDocument(collection, path);
        return Optional.of((Document)document.load((String)data.get()));
    }

    @Override
    public Map<PersistencePath, Document> readOrEmpty(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        if (paths.isEmpty()) {
            return Collections.emptyMap();
        }
        LinkedHashMap<PersistencePath, Document> map = new LinkedHashMap<PersistencePath, Document>();
        Map<PersistencePath, Document> data = this.read(collection, paths);
        for (PersistencePath path : paths) {
            map.put(path, data.getOrDefault(path, this.createDocument(collection, path)));
        }
        return map;
    }

    @Override
    public Map<PersistencePath, Document> read(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return paths.isEmpty() ? Collections.emptyMap() : this.getRead().read(collection, paths).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> {
            Document document = this.createDocument(collection, (PersistencePath)entry.getKey());
            return (Document)document.load((String)entry.getValue());
        }));
    }

    @Override
    public Map<PersistencePath, Document> readAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.getRead().readAll(collection).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> {
            Document document = this.createDocument(collection, (PersistencePath)entry.getKey());
            return (Document)document.load((String)entry.getValue());
        }));
    }

    @Override
    public Stream<PersistenceEntity<Document>> readByProperty(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, Object propertyValue) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        List<String> pathParts = property.toParts();
        Predicate<PersistenceEntity> documentFilter = entity -> {
            if (pathParts.size() == 1) {
                return this.compare(propertyValue, ((Document)entity.getValue()).get((String)pathParts.get(0)));
            }
            Map<String, Object> document = ((Document)entity.getValue()).asMap(this.simplifier, true);
            return this.compare(propertyValue, this.extractValue(document, pathParts));
        };
        if (this.getRead().isCanReadByProperty()) {
            return this.getRead().readByProperty(collection, property, propertyValue).map(this.entityToDocumentMapper(collection)).filter(entity -> this.getRead().isNativeIndexes() || documentFilter.test((PersistenceEntity)entity));
        }
        boolean stringSearch = this.getRead().isUseStringSearch() && this.getWrite().canUseToString(propertyValue);
        return this.getRead().streamAll(collection).filter(entity -> !stringSearch || ((String)entity.getValue()).contains(String.valueOf(propertyValue))).map(this.entityToDocumentMapper(collection)).filter(documentFilter);
    }

    @Override
    public Stream<PersistenceEntity<Document>> streamAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.getRead().streamAll(collection).map(this.entityToDocumentMapper(collection));
    }

    @Override
    public long count(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.getRead().count(collection);
    }

    @Override
    public boolean exists(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.getRead().exists(collection, path);
    }

    @Override
    public boolean write(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull Document document) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (document == null) {
            throw new NullPointerException("document is marked non-null but is null");
        }
        this.updateIndex(collection, path, document);
        return this.getWrite().write(collection, path, this.update(document, collection).saveToString());
    }

    @Override
    public long write(@NonNull PersistenceCollection collection, @NonNull Map<PersistencePath, Document> entities) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (entities == null) {
            throw new NullPointerException("entities is marked non-null but is null");
        }
        if (entities.isEmpty()) {
            return 0L;
        }
        LinkedHashMap<PersistencePath, String> rawMap = new LinkedHashMap<PersistencePath, String>();
        for (Map.Entry<PersistencePath, Document> entry : entities.entrySet()) {
            this.updateIndex(collection, entry.getKey(), entry.getValue());
            rawMap.put(entry.getKey(), this.update(entry.getValue(), collection).saveToString());
        }
        return this.getWrite().write(collection, (Map<PersistencePath, String>)rawMap);
    }

    @Override
    public boolean delete(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.getWrite().delete(collection, path);
    }

    @Override
    public long delete(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return this.getWrite().delete(collection, paths);
    }

    @Override
    public boolean deleteAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.getWrite().deleteAll(collection);
    }

    @Override
    public long deleteAll() {
        return this.getWrite().deleteAll();
    }

    public Document createDocument(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        Document config = this.update(ConfigManager.create(Document.class), collection);
        config.setPath(path);
        return config;
    }

    protected Function<PersistenceEntity<String>, PersistenceEntity<Document>> entityToDocumentMapper(PersistenceCollection collection) {
        return entity -> {
            Document document = this.createDocument(collection, entity.getPath());
            document.load((String)entity.getValue());
            return entity.into(document);
        };
    }

    protected Object extractValue(Map<?, ?> document, List<String> pathParts) {
        for (String part : pathParts) {
            Object element = document.get(part);
            if (element instanceof Map) {
                document = (Map)element;
                continue;
            }
            return element;
        }
        return null;
    }

    protected boolean compare(Object object1, Object object2) {
        if (object1 == null && object2 == null) {
            return true;
        }
        if (object1 == null || object2 == null) {
            return false;
        }
        if (object1 instanceof Number && object2 instanceof Number) {
            return ((Number)object1).doubleValue() == ((Number)object2).doubleValue();
        }
        if (object1.getClass() == object2.getClass()) {
            return object1.equals(object2);
        }
        if (object1 instanceof String && object2 instanceof Number || object1 instanceof Number && object2 instanceof String) {
            try {
                return new BigDecimal(String.valueOf(object1)).compareTo(new BigDecimal(String.valueOf(object2))) == 0;
            } catch (NumberFormatException ignored) {
                return false;
            }
        }
        if (object1 instanceof String && object2 instanceof UUID || object1 instanceof UUID && object2 instanceof String) {
            return Objects.equals(String.valueOf(object1), String.valueOf(object2));
        }
        throw new IllegalArgumentException("cannot compare " + object1 + " [" + object1.getClass() + "] to " + object2 + " [" + object2.getClass() + "]");
    }

    public Document update(Document document, PersistenceCollection collection) {
        if (document.getDeclaration() == null) {
            document.updateDeclaration();
        }
        if (document.getConfigurer() == null) {
            document.setConfigurer(this.configurerProvider.get());
            document.getConfigurer().setRegistry(this.serdesRegistry);
        }
        if (document.getPersistence() == null) {
            document.setPersistence(this);
        }
        if (document.getCollection() == null) {
            document.setCollection(collection);
        }
        return document;
    }

    @Override
    public void close() throws IOException {
        this.getRead().close();
        if (this.getRead().equals(this.getWrite())) {
            return;
        }
        this.getWrite().close();
    }

    public ConfigurerProvider getConfigurerProvider() {
        return this.configurerProvider;
    }

    public OkaeriSerdesPack[] getSerdesPacks() {
        return this.serdesPacks;
    }
}

