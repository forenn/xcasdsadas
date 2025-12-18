/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.repository;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.DocumentRepository;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import lombok.NonNull;

public class DefaultDocumentRepository<T extends Document>
implements DocumentRepository<Object, T> {
    private final DocumentPersistence persistence;
    private final PersistenceCollection collection;
    private final Class<T> documentType;

    private static PersistencePath toPath(Object object) {
        if (object instanceof PersistencePath) {
            return (PersistencePath)object;
        }
        return PersistencePath.of(String.valueOf(object));
    }

    @Override
    public long count() {
        return this.persistence.count(this.collection);
    }

    @Override
    public boolean deleteAll() {
        return this.persistence.deleteAll(this.collection);
    }

    @Override
    public long deleteAllByPath(@NonNull Iterable<?> paths) {
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        return this.persistence.delete(this.collection, StreamSupport.stream(paths.spliterator(), false).map(DefaultDocumentRepository::toPath).collect(Collectors.toSet()));
    }

    @Override
    public boolean deleteByPath(@NonNull Object path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.persistence.delete(this.collection, DefaultDocumentRepository.toPath(path));
    }

    @Override
    public boolean existsByPath(@NonNull Object path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.persistence.exists(this.collection, DefaultDocumentRepository.toPath(path));
    }

    @Override
    public Stream<T> streamAll() {
        return this.persistence.streamAll(this.collection).map(document -> document.into(this.documentType)).map(PersistenceEntity::getValue);
    }

    @Override
    public Collection<T> findAll() {
        return this.persistence.readAll(this.collection).values().stream().map(entity -> entity.into(this.documentType)).collect(Collectors.toList());
    }

    @Override
    public Collection<T> findAllByPath(@NonNull Iterable<?> paths) {
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        Set<PersistencePath> pathSet = StreamSupport.stream(paths.spliterator(), false).map(DefaultDocumentRepository::toPath).collect(Collectors.toSet());
        return this.persistence.read(this.collection, pathSet).values().stream().map(document -> document.into(this.documentType)).collect(Collectors.toList());
    }

    @Override
    public Collection<T> findOrCreateAllByPath(@NonNull Iterable<?> paths) {
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        Set<PersistencePath> pathSet = StreamSupport.stream(paths.spliterator(), false).map(DefaultDocumentRepository::toPath).collect(Collectors.toSet());
        return this.persistence.readOrEmpty(this.collection, pathSet).values().stream().map(document -> document.into(this.documentType)).collect(Collectors.toList());
    }

    @Override
    public Optional<T> findByPath(@NonNull Object path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.persistence.read(this.collection, DefaultDocumentRepository.toPath(path)).map(document -> document.into(this.documentType));
    }

    @Override
    public T findOrCreateByPath(@NonNull Object path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        Document document = this.persistence.readOrEmpty(this.collection, DefaultDocumentRepository.toPath(path));
        return document.into(this.documentType);
    }

    @Override
    public T save(@NonNull T document) {
        if (document == null) {
            throw new NullPointerException("document is marked non-null but is null");
        }
        this.persistence.write(this.collection, ((Document)document).getPath(), (Document)document);
        return document;
    }

    @Override
    public Iterable<T> saveAll(@NonNull Iterable<T> documents) {
        if (documents == null) {
            throw new NullPointerException("documents is marked non-null but is null");
        }
        Map<PersistencePath, Document> documentMap = StreamSupport.stream(documents.spliterator(), false).collect(Collectors.toMap(Document::getPath, Function.identity()));
        this.persistence.write(this.collection, documentMap);
        return documents;
    }

    @Override
    public DocumentPersistence getPersistence() {
        return this.persistence;
    }

    @Override
    public PersistenceCollection getCollection() {
        return this.collection;
    }

    @Override
    public Class<T> getDocumentType() {
        return this.documentType;
    }

    public DefaultDocumentRepository(DocumentPersistence persistence, PersistenceCollection collection, Class<T> documentType) {
        this.persistence = persistence;
        this.collection = collection;
        this.documentType = documentType;
    }
}

