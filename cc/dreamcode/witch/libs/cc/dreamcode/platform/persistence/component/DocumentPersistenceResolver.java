/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.DreamPersistence;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.StorageConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoClient;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoClients;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.HikariConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.json.gson.JsonGsonConfigurer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.json.simple.JsonSimpleConfigurer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.SerdesCommons;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.flat.FlatPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.jdbc.H2Persistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.jdbc.MariaDbPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.mongo.MongoPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.RawPersistence;
import java.util.Map;
import lombok.NonNull;

public class DocumentPersistenceResolver
implements ComponentClassResolver<DocumentPersistence> {
    private final DreamPlatform dreamPlatform;
    private final StorageConfig storageConfig;

    @Inject
    public DocumentPersistenceResolver(DreamPlatform dreamPlatform, StorageConfig storageConfig) {
        this.dreamPlatform = dreamPlatform;
        this.storageConfig = storageConfig;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<DocumentPersistence> documentPersistenceClass) {
        if (documentPersistenceClass == null) {
            throw new NullPointerException("documentPersistenceClass is marked non-null but is null");
        }
        return DocumentPersistence.class.isAssignableFrom(documentPersistenceClass);
    }

    @Override
    public String getComponentName() {
        return "persistence";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull DocumentPersistence documentPersistence) {
        if (documentPersistence == null) {
            throw new NullPointerException("documentPersistence is marked non-null but is null");
        }
        return new MapBuilder<String, String>().put("type", this.storageConfig.storageType.getName()).put("prefix", this.storageConfig.prefix).build();
    }

    @Override
    public DocumentPersistence resolve(@NonNull Injector injector, @NonNull Class<DocumentPersistence> documentPersistenceClass) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (documentPersistenceClass == null) {
            throw new NullPointerException("documentPersistenceClass is marked non-null but is null");
        }
        PersistencePath persistencePath = PersistencePath.of(this.storageConfig.prefix);
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        if (!(this.dreamPlatform instanceof DreamPersistence)) {
            throw new PlatformException(this.dreamPlatform.getClass().getSimpleName() + " class must implement DreamPersistence.");
        }
        DreamPersistence dreamPersistence = (DreamPersistence)((Object)this.dreamPlatform);
        switch (this.storageConfig.storageType) {
            case FLAT: {
                return new DocumentPersistence((RawPersistence)new FlatPersistence(this.dreamPlatform.getDataFolder(), ".json"), JsonGsonConfigurer::new, new SerdesCommons(), dreamPersistence.getPersistenceSerdesPack());
            }
            case MYSQL: {
                HikariConfig mariadbHikari = new HikariConfig();
                mariadbHikari.setJdbcUrl(this.storageConfig.uri);
                return new DocumentPersistence((RawPersistence)new MariaDbPersistence(persistencePath, mariadbHikari), JsonSimpleConfigurer::new, new SerdesCommons(), dreamPersistence.getPersistenceSerdesPack());
            }
            case H2: {
                HikariConfig jdbcHikari = new HikariConfig();
                jdbcHikari.setJdbcUrl(this.storageConfig.uri);
                return new DocumentPersistence((RawPersistence)new H2Persistence(persistencePath, jdbcHikari), JsonSimpleConfigurer::new, new SerdesCommons(), dreamPersistence.getPersistenceSerdesPack());
            }
            case MONGO: {
                MongoClient mongoClient = MongoClients.create(this.storageConfig.uri);
                return new DocumentPersistence((RawPersistence)new MongoPersistence(persistencePath, mongoClient, this.storageConfig.prefix), JsonSimpleConfigurer::new, new SerdesCommons(), dreamPersistence.getPersistenceSerdesPack());
            }
        }
        throw new PlatformException("Unknown data type: " + (Object)((Object)this.storageConfig.storageType));
    }
}

