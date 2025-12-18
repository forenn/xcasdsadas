/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import java.io.Closeable;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

public interface Persistence<T>
extends Closeable {
    public void registerCollection(PersistenceCollection var1);

    public long fixIndexes(PersistenceCollection var1);

    public void setAutoFlush(boolean var1);

    public void flush();

    public boolean updateIndex(PersistenceCollection var1, PersistencePath var2, IndexProperty var3, String var4);

    public boolean updateIndex(PersistenceCollection var1, PersistencePath var2, T var3);

    public boolean updateIndex(PersistenceCollection var1, PersistencePath var2);

    public boolean dropIndex(PersistenceCollection var1, PersistencePath var2, IndexProperty var3);

    public boolean dropIndex(PersistenceCollection var1, PersistencePath var2);

    public boolean dropIndex(PersistenceCollection var1, IndexProperty var2);

    public Set<PersistencePath> findMissingIndexes(PersistenceCollection var1, Set<IndexProperty> var2);

    public PersistencePath getBasePath();

    public long count(PersistenceCollection var1);

    public boolean exists(PersistenceCollection var1, PersistencePath var2);

    public Optional<T> read(PersistenceCollection var1, PersistencePath var2);

    public T readOrEmpty(PersistenceCollection var1, PersistencePath var2);

    public Map<PersistencePath, T> read(PersistenceCollection var1, Collection<PersistencePath> var2);

    public Map<PersistencePath, T> readOrEmpty(PersistenceCollection var1, Collection<PersistencePath> var2);

    public Map<PersistencePath, T> readAll(PersistenceCollection var1);

    public Stream<PersistenceEntity<T>> readByProperty(PersistenceCollection var1, PersistencePath var2, Object var3);

    public Stream<PersistenceEntity<T>> streamAll(PersistenceCollection var1);

    public boolean write(PersistenceCollection var1, PersistencePath var2, T var3);

    public long write(PersistenceCollection var1, Map<PersistencePath, T> var2);

    public boolean delete(PersistenceCollection var1, PersistencePath var2);

    public long delete(PersistenceCollection var1, Collection<PersistencePath> var2);

    public boolean deleteAll(PersistenceCollection var1);

    public long deleteAll();
}

