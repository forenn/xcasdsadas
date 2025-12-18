/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.DocumentRepository;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.RepositoryDeclaration;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class DocumentRepositoryResolver
implements ComponentClassResolver<DocumentRepository> {
    private final DreamPlatform platform;
    private final DocumentPersistence documentPersistence;

    @Inject
    public DocumentRepositoryResolver(DreamPlatform platform, DocumentPersistence documentPersistence) {
        this.platform = platform;
        this.documentPersistence = documentPersistence;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<DocumentRepository> documentRepositoryClass) {
        if (documentRepositoryClass == null) {
            throw new NullPointerException("documentRepositoryClass is marked non-null but is null");
        }
        return DocumentRepository.class.isAssignableFrom(documentRepositoryClass);
    }

    @Override
    public String getComponentName() {
        return "repository";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull DocumentRepository documentRepository) {
        if (documentRepository == null) {
            throw new NullPointerException("documentRepository is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public DocumentRepository resolve(@NonNull Injector injector, @NonNull Class<DocumentRepository> documentRepositoryClass) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (documentRepositoryClass == null) {
            throw new NullPointerException("documentRepositoryClass is marked non-null but is null");
        }
        PersistenceCollection persistenceCollection = PersistenceCollection.of(documentRepositoryClass);
        this.documentPersistence.registerCollection(persistenceCollection);
        return RepositoryDeclaration.of(documentRepositoryClass).newProxy(this.documentPersistence, persistenceCollection, this.platform.getClass().getClassLoader());
    }
}

