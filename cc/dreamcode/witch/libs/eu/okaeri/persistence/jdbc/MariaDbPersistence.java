/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.jdbc;

import cc.dreamcode.witch.libs.com.zaxxer.hikari.HikariConfig;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.HikariDataSource;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.index.IndexProperty;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.jdbc.JdbcPersistence;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import lombok.NonNull;

public class MariaDbPersistence
extends JdbcPersistence {
    public MariaDbPersistence(@NonNull PersistencePath basePath, @NonNull HikariConfig hikariConfig) {
        super(basePath, hikariConfig);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (hikariConfig == null) {
            throw new NullPointerException("hikariConfig is marked non-null but is null");
        }
    }

    public MariaDbPersistence(@NonNull PersistencePath basePath, @NonNull HikariDataSource dataSource) {
        super(basePath, dataSource);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (dataSource == null) {
            throw new NullPointerException("dataSource is marked non-null but is null");
        }
    }

    @Override
    public boolean updateIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property, String identity) {
        boolean bl;
        block11: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (path == null) {
                throw new NullPointerException("path is marked non-null but is null");
            }
            if (property == null) {
                throw new NullPointerException("property is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String indexTable = this.indexTable(collection);
            String sql = "insert into `" + indexTable + "` (`key`, `property`, `identity`) values (?, ?, ?) on duplicate key update `identity` = ?";
            String key = path.getValue();
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, key);
                prepared.setString(2, property.getValue());
                prepared.setString(3, identity);
                prepared.setString(4, identity);
                boolean bl2 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block11;
            } catch (Throwable throwable) {
                try {
                    if (connection != null) {
                        try {
                            connection.close();
                        } catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                } catch (SQLException exception) {
                    throw new RuntimeException("cannot update index " + indexTable + " -> " + key + " = " + identity, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        String collectionTable = this.table(collection);
        int keyLength = collection.getKeyLength();
        String sql = "create table if not exists `" + collectionTable + "` (`key` varchar(" + keyLength + ") primary key not null,`value` json not null)engine = InnoDB character set = utf8mb4;";
        String alterKeySql = "alter table `" + collectionTable + "` MODIFY COLUMN `key` varchar(" + keyLength + ") not null";
        try (Connection connection = this.getDataSource().getConnection();){
            connection.createStatement().execute(sql);
            connection.createStatement().execute(alterKeySql);
        } catch (SQLException exception) {
            throw new RuntimeException("cannot register collection", exception);
        }
        Set<IndexProperty> indexes = collection.getIndexes();
        int identityLength = collection.getMaxIndexIdentityLength();
        int propertyLength = collection.getMaxIndexPropertyLength();
        indexes.forEach(index -> this.registerIndex(collection, (IndexProperty)index, identityLength, propertyLength));
        super.registerCollection(collection);
    }

    private void registerIndex(@NonNull PersistenceCollection collection, @NonNull IndexProperty property, int identityLength, int propertyLength) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        int keyLength = collection.getKeyLength();
        String indexTable = this.indexTable(collection);
        String tableSql = "create table if not exists `" + indexTable + "` (`key` varchar(" + keyLength + ") not null,`property` varchar(" + propertyLength + ") not null,`identity` varchar(" + identityLength + ") not null,primary key(`key`, `property`),index (`identity`),index (`property`, `identity`))engine = InnoDB character set = utf8mb4;";
        String alterKeySql = "alter table `" + indexTable + "` MODIFY COLUMN `key` varchar(" + keyLength + ") not null";
        String alterPropertySql = "alter table `" + indexTable + "` MODIFY COLUMN `property` varchar(" + propertyLength + ") not null";
        String alterIdentitySql = "alter table `" + indexTable + "` MODIFY COLUMN `identity` varchar(" + identityLength + ") not null";
        try (Connection connection = this.getDataSource().getConnection();){
            connection.createStatement().execute(tableSql);
            connection.createStatement().execute(alterKeySql);
            connection.createStatement().execute(alterPropertySql);
            connection.createStatement().execute(alterIdentitySql);
        } catch (SQLException exception) {
            throw new RuntimeException("cannot register collection", exception);
        }
    }

    @Override
    public Stream<PersistenceEntity<String>> readByProperty(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, Object propertyValue) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        return this.isIndexed(collection, property) ? this.readByPropertyIndexed(collection, IndexProperty.of(property.getValue()), propertyValue) : this.readByPropertyJsonExtract(collection, property, propertyValue);
    }

    private Stream<PersistenceEntity<String>> readByPropertyJsonExtract(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, Object propertyValue) {
        Stream<PersistenceEntity<String>> stream;
        block11: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (property == null) {
                throw new NullPointerException("property is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "select `key`, `value` from `" + this.table(collection) + "` where json_extract(`value`, ?) = ?";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, property.toSqlJsonPath());
                prepared.setObject(2, propertyValue);
                ResultSet resultSet = prepared.executeQuery();
                ArrayList<PersistenceEntity<String>> results = new ArrayList<PersistenceEntity<String>>();
                while (resultSet.next()) {
                    String key = resultSet.getString("key");
                    String value = resultSet.getString("value");
                    results.add(new PersistenceEntity<String>(PersistencePath.of(key), value));
                }
                stream = results.stream();
                if (connection == null) break block11;
            } catch (Throwable throwable) {
                try {
                    if (connection != null) {
                        try {
                            connection.close();
                        } catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                } catch (SQLException exception) {
                    throw new RuntimeException("cannot ready by property from " + collection, exception);
                }
            }
            connection.close();
        }
        return stream;
    }

    @Override
    public boolean write(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull String raw) {
        boolean bl;
        block11: {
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
            String sql = "insert into `" + this.table(collection) + "` (`key`, `value`) values (?, ?) on duplicate key update `value` = ?";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, path.getValue());
                prepared.setString(2, raw);
                prepared.setString(3, raw);
                boolean bl2 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block11;
            } catch (Throwable throwable) {
                try {
                    if (connection != null) {
                        try {
                            connection.close();
                        } catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                } catch (SQLException exception) {
                    throw new RuntimeException("cannot write " + path + " to " + collection, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public long write(@NonNull PersistenceCollection collection, @NonNull Map<PersistencePath, String> entities) {
        long l;
        block11: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (entities == null) {
                throw new NullPointerException("entities is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "insert into `" + this.table(collection) + "` (`key`, `value`) values (?, ?) on duplicate key update `value` = ?";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                connection.setAutoCommit(false);
                for (Map.Entry<PersistencePath, String> entry : entities.entrySet()) {
                    prepared.setString(1, entry.getKey().getValue());
                    prepared.setString(2, entry.getValue());
                    prepared.setString(3, entry.getValue());
                    prepared.addBatch();
                }
                int changes = prepared.executeUpdate();
                connection.commit();
                l = changes;
                if (connection == null) break block11;
            } catch (Throwable throwable) {
                try {
                    if (connection != null) {
                        try {
                            connection.close();
                        } catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                } catch (SQLException exception) {
                    throw new RuntimeException("cannot write " + entities + " to " + collection, exception);
                }
            }
            connection.close();
        }
        return l;
    }
}

