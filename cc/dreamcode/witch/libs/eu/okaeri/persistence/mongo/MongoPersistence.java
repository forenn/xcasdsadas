/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.mongo;

import cc.dreamcode.witch.libs.com.mongodb.BasicDBObject;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoClient;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoCollection;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoDatabase;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Filters;
import cc.dreamcode.witch.libs.com.mongodb.client.model.IndexModel;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Indexes;
import cc.dreamcode.witch.libs.com.mongodb.client.model.ReplaceOneModel;
import cc.dreamcode.witch.libs.com.mongodb.client.model.ReplaceOptions;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.NativeRawPersistence;
import cc.dreamcode.witch.libs.org.bson.Document;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import lombok.NonNull;

public class MongoPersistence
extends NativeRawPersistence {
    private static final Logger LOGGER = Logger.getLogger(MongoPersistence.class.getSimpleName());
    private static final ReplaceOptions REPLACE_OPTIONS = new ReplaceOptions().upsert(true);
    private MongoClient client;
    private MongoDatabase database;

    public MongoPersistence(@NonNull PersistencePath basePath, @NonNull MongoClient client, @NonNull String databaseName) {
        super(basePath, true, false, true, false, true);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (client == null) {
            throw new NullPointerException("client is marked non-null but is null");
        }
        if (databaseName == null) {
            throw new NullPointerException("databaseName is marked non-null but is null");
        }
        this.connect(client, databaseName);
    }

    private void connect(@NonNull MongoClient client, @NonNull String databaseName) {
        if (client == null) {
            throw new NullPointerException("client is marked non-null but is null");
        }
        if (databaseName == null) {
            throw new NullPointerException("databaseName is marked non-null but is null");
        }
        do {
            try {
                this.client = client;
                MongoDatabase database = client.getDatabase(databaseName);
                database.runCommand(new Document("ping", 1));
                this.database = database;
            } catch (Exception exception) {
                if (exception.getCause() != null) {
                    LOGGER.severe("[" + this.getBasePath().getValue() + "] Cannot connect with database (waiting 30s): " + exception.getMessage() + " caused by " + exception.getCause().getMessage());
                } else {
                    LOGGER.severe("[" + this.getBasePath().getValue() + "] Cannot connect with database (waiting 30s): " + exception.getMessage());
                }
                Thread.sleep(30000L);
            }
        } while (this.database == null);
    }

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (!collection.getIndexes().isEmpty()) {
            this.mongo(collection).createIndexes(collection.getIndexes().stream().map(index -> new IndexModel(Indexes.ascending(index.getValue()))).collect(Collectors.toList()));
        }
        super.registerCollection(collection);
    }

    @Override
    public Stream<PersistenceEntity<String>> readByProperty(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, Object propertyValue) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return StreamSupport.stream(this.mongo(collection).find().filter(Filters.in(property.toMongoPath(), propertyValue)).map(object -> this.transformMongoObject(collection, (BasicDBObject)object)).spliterator(), false);
    }

    @Override
    public Optional<String> read(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return Optional.ofNullable(this.mongo(collection).find().filter(Filters.eq("_id", path.getValue())).map(object -> this.transformMongoObject(collection, (BasicDBObject)object).getValue()).first());
    }

    @Override
    public Map<PersistencePath, String> read(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        if (paths.isEmpty()) {
            return Collections.emptyMap();
        }
        List keys = paths.stream().map(PersistencePath::getValue).collect(Collectors.toList());
        return this.mongo(collection).find().filter(Filters.in("_id", keys)).map(object -> this.transformMongoObject(collection, (BasicDBObject)object)).into(new ArrayList()).stream().collect(Collectors.toMap(PersistenceEntity::getPath, PersistenceEntity::getValue));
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
        return StreamSupport.stream(this.mongo(collection).find().map(object -> this.transformMongoObject(collection, (BasicDBObject)object)).spliterator(), false);
    }

    @Override
    public long count(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        return this.mongo(collection).countDocuments();
    }

    @Override
    public boolean exists(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.read(collection, path).isPresent();
    }

    @Override
    public boolean write(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull String document) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        if (document == null) {
            throw new NullPointerException("document is marked non-null but is null");
        }
        BasicDBObject data = BasicDBObject.parse(document);
        data.put("_id", path.getValue());
        Bson filters = Filters.in("_id", path.getValue());
        return this.mongo(collection).replaceOne(filters, data, REPLACE_OPTIONS).getModifiedCount() > 0L;
    }

    @Override
    public long write(@NonNull PersistenceCollection collection, @NonNull Map<PersistencePath, String> entities) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (entities == null) {
            throw new NullPointerException("entities is marked non-null but is null");
        }
        if (entities.isEmpty()) {
            return 0L;
        }
        return this.mongo(collection).bulkWrite(entities.entrySet().stream().map(entry -> {
            BasicDBObject data = BasicDBObject.parse((String)entry.getValue());
            data.put("_id", ((PersistencePath)entry.getKey()).getValue());
            return data;
        }).map(document -> new ReplaceOneModel<BasicDBObject>(Filters.in("_id", document.get("_id")), (BasicDBObject)document, REPLACE_OPTIONS)).collect(Collectors.toList())).getModifiedCount();
    }

    @Override
    public boolean delete(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.mongo(collection).deleteOne(Filters.eq("_id", path.getValue())).getDeletedCount() > 0L;
    }

    @Override
    public long delete(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        List keys = paths.stream().map(PersistencePath::getValue).collect(Collectors.toList());
        return this.mongo(collection).deleteMany(Filters.in("_id", keys)).getDeletedCount();
    }

    @Override
    public boolean deleteAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.mongo(collection).drop();
        return true;
    }

    @Override
    public long deleteAll() {
        throw new RuntimeException("Not implemented yet");
    }

    @Override
    public void close() throws IOException {
        this.getClient().close();
    }

    protected MongoCollection<BasicDBObject> mongo(PersistenceCollection collection) {
        String identifier = this.getBasePath().sub(collection).toSqlIdentifier();
        return this.getDatabase().getCollection(identifier, BasicDBObject.class);
    }

    protected PersistenceEntity<String> transformMongoObject(PersistenceCollection collection, BasicDBObject object) {
        PersistencePath path = PersistencePath.of(object.getString("_id"));
        object.remove("_id");
        return new PersistenceEntity<String>(path, object.toJson());
    }

    public MongoClient getClient() {
        return this.client;
    }

    public MongoDatabase getDatabase() {
        return this.database;
    }
}

