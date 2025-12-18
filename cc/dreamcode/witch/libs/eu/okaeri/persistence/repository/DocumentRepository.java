/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.repository;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Stream;

public interface DocumentRepository<PATH, T extends Document> {
    public DocumentPersistence getPersistence();

    public PersistenceCollection getCollection();

    public Class<? extends Document> getDocumentType();

    public long count();

    public boolean deleteAll();

    public long deleteAllByPath(Iterable<? extends PATH> var1);

    public boolean deleteByPath(PATH var1);

    public boolean existsByPath(PATH var1);

    public Collection<T> findAll();

    public Stream<T> streamAll();

    public Collection<T> findAllByPath(Iterable<? extends PATH> var1);

    public Collection<T> findOrCreateAllByPath(Iterable<? extends PATH> var1);

    public Optional<T> findByPath(PATH var1);

    public T findOrCreateByPath(PATH var1);

    public T save(T var1);

    public Iterable<T> saveAll(Iterable<T> var1);
}

