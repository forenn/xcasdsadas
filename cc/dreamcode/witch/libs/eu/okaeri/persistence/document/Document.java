/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document;

import cc.dreamcode.witch.libs.eu.okaeri.configs.ConfigManager;
import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Exclude;
import cc.dreamcode.witch.libs.eu.okaeri.configs.exception.OkaeriException;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import java.util.Optional;
import java.util.logging.Logger;
import lombok.NonNull;

public class Document
extends OkaeriConfig {
    @Exclude
    private static final boolean DEBUG = Boolean.parseBoolean(System.getProperty("okaeri.platform.debug", "false"));
    @Exclude
    private static final Logger LOGGER = Logger.getLogger(Document.class.getSimpleName());
    @Exclude
    private DocumentPersistence persistence;
    @Exclude
    private PersistencePath path;
    @Exclude
    private PersistenceCollection collection;
    @Exclude
    private Document cachedInto = this;

    @Override
    public Document save() throws OkaeriException {
        String logPath;
        long start = System.currentTimeMillis();
        String string = DEBUG ? (this.collection != null && this.path != null ? this.collection.sub(this.path).getValue() : "unknown/" + this.persistence) : (logPath = null);
        if (this.getBindFile() == null) {
            this.getPersistence().write(this.getCollection(), this.getPath(), this);
        } else {
            this.save(this.getBindFile());
        }
        if (DEBUG) {
            long took = System.currentTimeMillis() - start;
            LOGGER.info("[" + logPath + "] Document save took " + took + " ms");
        }
        return this;
    }

    @Override
    public OkaeriConfig load() throws OkaeriException {
        String logPath;
        long start = System.currentTimeMillis();
        String string = DEBUG ? (this.collection != null && this.path != null ? this.collection.sub(this.path).getValue() : "unknown/" + this.persistence) : (logPath = null);
        if (this.getBindFile() == null) {
            Optional<Document> document = this.getPersistence().read(this.getCollection(), this.getPath());
            if (!document.isPresent()) {
                throw new RuntimeException("Cannot #load, no result returned from persistence for path " + this.getPath());
            }
            this.load(document.get());
        } else {
            this.load(this.getBindFile());
        }
        return this;
    }

    @Override
    public OkaeriConfig saveDefaults() throws OkaeriException {
        throw new RuntimeException("saveDefaults() not available for ConfigDocument");
    }

    public <T extends Document> T into(@NonNull Class<T> configClazz) {
        if (configClazz == null) {
            throw new NullPointerException("configClazz is marked non-null but is null");
        }
        if (!configClazz.isInstance(this.cachedInto)) {
            Document newEntity = (Document)ConfigManager.transformCopy(this.cachedInto, configClazz);
            newEntity.setPath(this.cachedInto.getPath());
            newEntity.setCollection(this.cachedInto.getCollection());
            newEntity.setPersistence(this.cachedInto.getPersistence());
            this.cachedInto = newEntity;
        }
        return (T)this.cachedInto;
    }

    public String toString() {
        return "Document(persistence=" + this.getPersistence() + ", path=" + this.getPath() + ", collection=" + this.getCollection() + ")";
    }

    public DocumentPersistence getPersistence() {
        return this.persistence;
    }

    public void setPersistence(DocumentPersistence persistence) {
        this.persistence = persistence;
    }

    public PersistencePath getPath() {
        return this.path;
    }

    public void setPath(PersistencePath path) {
        this.path = path;
    }

    public PersistenceCollection getCollection() {
        return this.collection;
    }

    public void setCollection(PersistenceCollection collection) {
        this.collection = collection;
    }
}

