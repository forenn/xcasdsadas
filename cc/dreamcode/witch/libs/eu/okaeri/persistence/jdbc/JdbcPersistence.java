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
import cc.dreamcode.witch.libs.eu.okaeri.persistence.raw.RawPersistence;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.NonNull;

public class JdbcPersistence
extends RawPersistence {
    private static final Logger LOGGER = Logger.getLogger(JdbcPersistence.class.getSimpleName());
    protected HikariDataSource dataSource;

    public JdbcPersistence(@NonNull PersistencePath basePath, @NonNull HikariConfig hikariConfig) {
        super(basePath, true, true, false, true, true);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (hikariConfig == null) {
            throw new NullPointerException("hikariConfig is marked non-null but is null");
        }
        this.connect(hikariConfig);
    }

    public JdbcPersistence(@NonNull PersistencePath basePath, @NonNull HikariDataSource dataSource) {
        super(basePath, true, true, false, true, true);
        if (basePath == null) {
            throw new NullPointerException("basePath is marked non-null but is null");
        }
        if (dataSource == null) {
            throw new NullPointerException("dataSource is marked non-null but is null");
        }
        this.dataSource = dataSource;
    }

    protected void connect(@NonNull HikariConfig hikariConfig) {
        if (hikariConfig == null) {
            throw new NullPointerException("hikariConfig is marked non-null but is null");
        }
        do {
            try {
                this.dataSource = new HikariDataSource(hikariConfig);
            } catch (Exception exception) {
                if (exception.getCause() != null) {
                    LOGGER.severe("[" + this.getBasePath().getValue() + "] Cannot connect with database (waiting 30s): " + exception.getMessage() + " caused by " + exception.getCause().getMessage());
                } else {
                    LOGGER.severe("[" + this.getBasePath().getValue() + "] Cannot connect with database (waiting 30s): " + exception.getMessage());
                }
                Thread.sleep(30000L);
            }
        } while (this.dataSource == null);
    }

    @Override
    public void registerCollection(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        String collectionTable = this.table(collection);
        int keyLength = collection.getKeyLength();
        String sql = "create table if not exists `" + collectionTable + "` (`key` varchar(" + keyLength + ") primary key not null,`value` text not null)";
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
        String tableSql = "create table if not exists `" + indexTable + "` (`key` varchar(" + keyLength + ") not null,`property` varchar(" + propertyLength + ") not null,`identity` varchar(" + identityLength + ") not null,primary key(`key`, `property`))";
        String alterKeySql = "alter table `" + indexTable + "` MODIFY COLUMN `key` varchar(" + keyLength + ") not null";
        String alterPropertySql = "alter table `" + indexTable + "` MODIFY COLUMN `property` varchar(" + propertyLength + ") not null";
        String alterIdentitySql = "alter table `" + indexTable + "` MODIFY COLUMN `identity` varchar(" + identityLength + ") not null";
        String indexSql = "create index `identity` on `" + indexTable + "`(`identity`)";
        String index2Sql = "create index `property` on `" + indexTable + "`(`property`, identity`)";
        try (Connection connection = this.getDataSource().getConnection();){
            connection.createStatement().execute(tableSql);
            connection.createStatement().execute(alterKeySql);
            connection.createStatement().execute(alterPropertySql);
            connection.createStatement().execute(alterIdentitySql);
            try {
                connection.createStatement().execute(indexSql);
            } catch (SQLException sQLException) {
                // empty catch block
            }
            try {
                connection.createStatement().execute(index2Sql);
            } catch (SQLException sQLException) {
                // empty catch block
            }
        } catch (SQLException exception) {
            throw new RuntimeException("cannot register collection", exception);
        }
    }

    @Override
    public Set<PersistencePath> findMissingIndexes(@NonNull PersistenceCollection collection, @NonNull Set<IndexProperty> indexProperties) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (indexProperties == null) {
            throw new NullPointerException("indexProperties is marked non-null but is null");
        }
        if (indexProperties.isEmpty()) {
            return Collections.emptySet();
        }
        String table = this.table(collection);
        String indexTable = this.indexTable(collection);
        HashSet<PersistencePath> paths = new HashSet<PersistencePath>();
        String params = indexProperties.stream().map(e -> "?").collect(Collectors.joining(", "));
        String sql = "select `key` from `" + table + "` where (select count(1) from " + indexTable + " where `key` = `" + table + "`.`key` and `property` in (" + params + ")) != ?";
        try (Connection connection = this.getDataSource().getConnection();){
            PreparedStatement prepared = connection.prepareStatement(sql);
            int currentPrepared = 1;
            for (IndexProperty indexProperty : indexProperties) {
                prepared.setString(currentPrepared++, indexProperty.getValue());
            }
            prepared.setInt(currentPrepared, indexProperties.size());
            ResultSet resultSet = prepared.executeQuery();
            while (resultSet.next()) {
                paths.add(PersistencePath.of(resultSet.getString("key")));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("cannot search missing indexes for " + collection, exception);
        }
        return paths;
    }

    @Override
    public boolean updateIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property, String identity) {
        boolean bl;
        block30: {
            Connection connection;
            String sql;
            boolean exists;
            PreparedStatement prepared;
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
            String key = path.getValue();
            try (Connection connection2 = this.getDataSource().getConnection();){
                String sql2 = "select count(1) from `" + indexTable + "` where `key` = ? and `property` = ?";
                prepared = connection2.prepareStatement(sql2);
                prepared.setString(1, key);
                prepared.setString(2, property.getValue());
                ResultSet resultSet = prepared.executeQuery();
                exists = resultSet.next();
            } catch (SQLException exception) {
                throw new RuntimeException("cannot update index " + indexTable + "[" + property.getValue() + "] -> " + key + " = " + identity, exception);
            }
            if (exists) {
                boolean bl2;
                block29: {
                    sql = "update `" + indexTable + "` set `identity` = ? where `key` = ? and `property` = ?";
                    connection = this.getDataSource().getConnection();
                    try {
                        prepared = connection.prepareStatement(sql);
                        prepared.setString(1, identity);
                        prepared.setString(2, key);
                        prepared.setString(3, property.getValue());
                        boolean bl3 = bl2 = prepared.executeUpdate() > 0;
                        if (connection == null) break block29;
                    } catch (Throwable prepared2) {
                        try {
                            if (connection != null) {
                                try {
                                    connection.close();
                                } catch (Throwable throwable) {
                                    prepared2.addSuppressed(throwable);
                                }
                            }
                            throw prepared2;
                        } catch (SQLException exception) {
                            throw new RuntimeException("cannot update index " + indexTable + "[" + property.getValue() + "] -> " + key + " = " + identity, exception);
                        }
                    }
                    connection.close();
                }
                return bl2;
            }
            sql = "insert into `" + indexTable + "` (`key`, `property`, `identity`) values (?, ?, ?)";
            connection = this.getDataSource().getConnection();
            try {
                prepared = connection.prepareStatement(sql);
                prepared.setString(1, key);
                prepared.setString(2, property.getValue());
                prepared.setString(3, identity);
                boolean bl4 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block30;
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
                    throw new RuntimeException("cannot update index " + indexTable + "[" + property.getValue() + "] -> " + key + " = " + identity, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull IndexProperty property) {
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
            String sql = "delete from `" + indexTable + "` where `property` = ? and `key` = ?";
            String key = path.getValue();
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, property.getValue());
                prepared.setString(2, key);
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
                    throw new RuntimeException("cannot delete from index " + indexTable + "[" + property.getValue() + "] key = " + key, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        boolean bl;
        block10: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (path == null) {
                throw new NullPointerException("path is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String indexTable = this.indexTable(collection);
            String sql = "delete from `" + indexTable + "` where `key` = ?";
            String key = path.getValue();
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, key);
                boolean bl2 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block10;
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
                    throw new RuntimeException("cannot delete from index " + indexTable + " key = " + key, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public boolean dropIndex(@NonNull PersistenceCollection collection, @NonNull IndexProperty property) {
        boolean bl;
        block10: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (property == null) {
                throw new NullPointerException("property is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String indexTable = this.indexTable(collection);
            String sql = "delete from `" + indexTable + "` where `property` = ?";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, property.getValue());
                boolean bl2 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block10;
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
                    throw new RuntimeException("cannot truncate " + indexTable, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Optional<String> read(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        String sql = "select `value` from `" + this.table(collection) + "` where `key` = ? limit 1";
        try (Connection connection = this.getDataSource().getConnection();){
            PreparedStatement prepared = connection.prepareStatement(sql);
            prepared.setString(1, path.getValue());
            ResultSet resultSet = prepared.executeQuery();
            if (!resultSet.next()) return Optional.empty();
            Optional<String> optional = Optional.ofNullable(resultSet.getString("value"));
            return optional;
        } catch (SQLException exception) {
            throw new RuntimeException("cannot read " + path + " from " + collection, exception);
        }
    }

    @Override
    public Map<PersistencePath, String> read(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (paths == null) {
            throw new NullPointerException("paths is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        String keys = paths.stream().map(path -> "`key` = ?").collect(Collectors.joining(" or "));
        String sql = "select `key`, `value` from `" + this.table(collection) + "` where " + keys;
        LinkedHashMap<PersistencePath, String> map = new LinkedHashMap<PersistencePath, String>();
        try (Connection connection = this.getDataSource().getConnection();){
            PreparedStatement prepared = connection.prepareStatement(sql);
            int currentIndex = 1;
            for (PersistencePath path2 : paths) {
                prepared.setString(currentIndex++, path2.getValue());
            }
            ResultSet resultSet = prepared.executeQuery();
            while (resultSet.next()) {
                String key = resultSet.getString("key");
                String value = resultSet.getString("value");
                map.put(PersistencePath.of(key), value);
            }
        } catch (SQLException exception) {
            throw new RuntimeException("cannot read " + paths + " from " + collection, exception);
        }
        return map;
    }

    @Override
    public Map<PersistencePath, String> readAll(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        String sql = "select `key`, `value` from `" + this.table(collection) + "`";
        LinkedHashMap<PersistencePath, String> map = new LinkedHashMap<PersistencePath, String>();
        try (Connection connection = this.getDataSource().getConnection();){
            PreparedStatement prepared = connection.prepareStatement(sql);
            ResultSet resultSet = prepared.executeQuery();
            while (resultSet.next()) {
                String key = resultSet.getString("key");
                String value = resultSet.getString("value");
                map.put(PersistencePath.of(key), value);
            }
        } catch (SQLException exception) {
            throw new RuntimeException("cannot read all from " + collection, exception);
        }
        return map;
    }

    @Override
    public Stream<PersistenceEntity<String>> readByProperty(@NonNull PersistenceCollection collection, @NonNull PersistencePath property, @NonNull Object propertyValue) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (property == null) {
            throw new NullPointerException("property is marked non-null but is null");
        }
        if (propertyValue == null) {
            throw new NullPointerException("propertyValue is marked non-null but is null");
        }
        return this.isIndexed(collection, property) ? this.readByPropertyIndexed(collection, IndexProperty.of(property.getValue()), propertyValue) : this.streamAll(collection);
    }

    protected Stream<PersistenceEntity<String>> readByPropertyIndexed(@NonNull PersistenceCollection collection, @NonNull IndexProperty indexProperty, @NonNull Object propertyValue) {
        Stream<PersistenceEntity<String>> stream;
        block13: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (indexProperty == null) {
                throw new NullPointerException("indexProperty is marked non-null but is null");
            }
            if (propertyValue == null) {
                throw new NullPointerException("propertyValue is marked non-null but is null");
            }
            if (!this.canUseToString(propertyValue)) {
                return this.streamAll(collection);
            }
            this.checkCollectionRegistered(collection);
            String table = this.table(collection);
            String indexTable = this.indexTable(collection);
            String sql = "select indexer.`key`, `value` from `" + table + "` join `" + indexTable + "` indexer on `" + table + "`.`key` = indexer.`key` where indexer.`property` = ? and indexer.`identity` = ?";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, indexProperty.getValue());
                prepared.setString(2, String.valueOf(propertyValue));
                ResultSet resultSet = prepared.executeQuery();
                ArrayList<PersistenceEntity<String>> results = new ArrayList<PersistenceEntity<String>>();
                while (resultSet.next()) {
                    String key = resultSet.getString("key");
                    String value = resultSet.getString("value");
                    results.add(new PersistenceEntity<String>(PersistencePath.of(key), value));
                }
                stream = results.stream();
                if (connection == null) break block13;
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
    public Stream<PersistenceEntity<String>> streamAll(@NonNull PersistenceCollection collection) {
        Stream<PersistenceEntity<String>> stream;
        block10: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "select `key`, `value` from `" + this.table(collection) + "`";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                ResultSet resultSet = prepared.executeQuery();
                ArrayList<PersistenceEntity<String>> results = new ArrayList<PersistenceEntity<String>>();
                while (resultSet.next()) {
                    String key = resultSet.getString("key");
                    String value = resultSet.getString("value");
                    results.add(new PersistenceEntity<String>(PersistencePath.of(key), value));
                }
                stream = results.stream();
                if (connection == null) break block10;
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
                    throw new RuntimeException("cannot stream all from " + collection, exception);
                }
            }
            connection.close();
        }
        return stream;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public long count(@NonNull PersistenceCollection collection) {
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        this.checkCollectionRegistered(collection);
        String sql = "select count(1) from `" + this.table(collection) + "`";
        try (Connection connection = this.getDataSource().getConnection();){
            PreparedStatement prepared = connection.prepareStatement(sql);
            ResultSet resultSet = prepared.executeQuery();
            if (!resultSet.next()) return 0L;
            long l = resultSet.getLong(1);
            return l;
        } catch (SQLException exception) {
            throw new RuntimeException("cannot count " + collection, exception);
        }
    }

    @Override
    public boolean exists(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        boolean bl;
        block10: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (path == null) {
                throw new NullPointerException("path is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "select 1 from `" + this.table(collection) + "` where `key` = ? limit 1";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, path.getValue());
                ResultSet resultSet = prepared.executeQuery();
                bl = resultSet.next();
                if (connection == null) break block10;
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
                    throw new RuntimeException("cannot check if " + path + " exists in " + collection, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public boolean write(@NonNull PersistenceCollection collection, @NonNull PersistencePath path, @NonNull String raw) {
        boolean bl;
        block21: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (path == null) {
                throw new NullPointerException("path is marked non-null but is null");
            }
            if (raw == null) {
                throw new NullPointerException("raw is marked non-null but is null");
            }
            if (this.read(collection, path).isPresent()) {
                boolean bl2;
                block20: {
                    String sql = "update `" + this.table(collection) + "` set `value` = ? where `key` = ?";
                    Connection connection = this.getDataSource().getConnection();
                    try {
                        PreparedStatement prepared = connection.prepareStatement(sql);
                        prepared.setString(1, raw);
                        prepared.setString(2, path.getValue());
                        boolean bl3 = bl2 = prepared.executeUpdate() > 0;
                        if (connection == null) break block20;
                    } catch (Throwable prepared) {
                        try {
                            if (connection != null) {
                                try {
                                    connection.close();
                                } catch (Throwable throwable) {
                                    prepared.addSuppressed(throwable);
                                }
                            }
                            throw prepared;
                        } catch (SQLException exception) {
                            throw new RuntimeException("cannot write " + path + " to " + collection, exception);
                        }
                    }
                    connection.close();
                }
                return bl2;
            }
            String sql = "insert into `" + this.table(collection) + "` (`key`, `value`) values (?, ?)";
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, path.getValue());
                prepared.setString(2, raw);
                boolean bl4 = bl = prepared.executeUpdate() > 0;
                if (connection == null) break block21;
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
    public boolean delete(@NonNull PersistenceCollection collection, @NonNull PersistencePath path) {
        boolean bl;
        block11: {
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (path == null) {
                throw new NullPointerException("path is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "delete from `" + this.table(collection) + "` where `key` = ?";
            String key = path.getValue();
            Set<IndexProperty> collectionIndexes = this.getKnownIndexes().get(collection.getValue());
            if (collectionIndexes != null) {
                collectionIndexes.forEach(index -> this.dropIndex(collection, path));
            }
            Connection connection = this.getDataSource().getConnection();
            try {
                PreparedStatement prepared = connection.prepareStatement(sql);
                prepared.setString(1, key);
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
                    throw new RuntimeException("cannot delete " + path + " from " + collection, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public long delete(@NonNull PersistenceCollection collection, @NonNull Collection<PersistencePath> paths) {
        long l;
        block22: {
            int currentIndex;
            PreparedStatement prepared;
            Connection connection;
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            if (paths == null) {
                throw new NullPointerException("paths is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            if (paths.isEmpty()) {
                return 0L;
            }
            this.checkCollectionRegistered(collection);
            String keys = paths.stream().map(path -> "`key` = ?").collect(Collectors.joining(" or "));
            String deleteSql = "delete from `" + this.table(collection) + "` where " + keys;
            String deleteIndexSql = "delete from `" + this.indexTable(collection) + "` where " + keys;
            try {
                connection = this.getDataSource().getConnection();
                try {
                    prepared = connection.prepareStatement(deleteIndexSql);
                    currentIndex = 1;
                    for (PersistencePath path2 : paths) {
                        prepared.setString(currentIndex++, path2.getValue());
                    }
                    prepared.executeUpdate();
                } finally {
                    if (connection != null) {
                        connection.close();
                    }
                }
            } catch (SQLException exception) {
                throw new RuntimeException("cannot delete " + paths + " from " + collection, exception);
            }
            connection = this.getDataSource().getConnection();
            try {
                prepared = connection.prepareStatement(deleteSql);
                currentIndex = 1;
                for (PersistencePath path2 : paths) {
                    prepared.setString(currentIndex++, path2.getValue());
                }
                l = prepared.executeUpdate();
                if (connection == null) break block22;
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
                    throw new RuntimeException("cannot delete " + paths + " from " + collection, exception);
                }
            }
            connection.close();
        }
        return l;
    }

    @Override
    public boolean deleteAll(@NonNull PersistenceCollection collection) {
        boolean bl;
        block18: {
            PreparedStatement prepared;
            Connection connection;
            if (collection == null) {
                throw new NullPointerException("collection is marked non-null but is null");
            }
            this.checkCollectionRegistered(collection);
            String sql = "truncate table `" + this.table(collection) + "`";
            String indexSql = "truncate table `" + this.indexTable(collection) + "`";
            try {
                connection = this.getDataSource().getConnection();
                try {
                    prepared = connection.prepareStatement(indexSql);
                    prepared.executeUpdate();
                } finally {
                    if (connection != null) {
                        connection.close();
                    }
                }
            } catch (SQLException exception) {
                throw new RuntimeException("cannot truncate " + collection, exception);
            }
            connection = this.getDataSource().getConnection();
            try {
                prepared = connection.prepareStatement(sql);
                prepared.executeUpdate();
                bl = true;
                if (connection == null) break block18;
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
                    throw new RuntimeException("cannot truncate " + collection, exception);
                }
            }
            connection.close();
        }
        return bl;
    }

    @Override
    public long deleteAll() {
        return this.getKnownCollections().values().stream().map(this::deleteAll).filter(Predicate.isEqual(true)).count();
    }

    @Override
    public void close() throws IOException {
        this.getDataSource().close();
    }

    protected String table(PersistenceCollection collection) {
        return this.getBasePath().sub(collection).toSqlIdentifier();
    }

    protected String indexTable(PersistenceCollection collection) {
        return this.getBasePath().sub(collection).sub("index").toSqlIdentifier();
    }

    public HikariDataSource getDataSource() {
        return this.dataSource;
    }
}

