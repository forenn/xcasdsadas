/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.repository;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;

public interface RepositoryMethodCaller {
    public Object call(DocumentPersistence var1, PersistenceCollection var2, Object[] var3);
}

