/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.zaxxer.hikari.pool;

import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyCallableStatement;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyConnection;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyDatabaseMetaData;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyPreparedStatement;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyResultSet;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.HikariProxyStatement;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.PoolEntry;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.ProxyConnection;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.ProxyLeakTask;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.pool.ProxyStatement;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.util.FastList;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public final class ProxyFactory {
    private ProxyFactory() {
    }

    static ProxyConnection getProxyConnection(PoolEntry poolEntry, Connection connection, FastList<Statement> fastList, ProxyLeakTask proxyLeakTask, boolean bl, boolean bl2) {
        return new HikariProxyConnection(poolEntry, connection, (FastList)fastList, proxyLeakTask, bl, bl2);
    }

    static Statement getProxyStatement(ProxyConnection proxyConnection, Statement statement) {
        return new HikariProxyStatement(proxyConnection, statement);
    }

    static CallableStatement getProxyCallableStatement(ProxyConnection proxyConnection, CallableStatement callableStatement) {
        return new HikariProxyCallableStatement(proxyConnection, callableStatement);
    }

    static PreparedStatement getProxyPreparedStatement(ProxyConnection proxyConnection, PreparedStatement preparedStatement) {
        return new HikariProxyPreparedStatement(proxyConnection, preparedStatement);
    }

    static ResultSet getProxyResultSet(ProxyConnection proxyConnection, ProxyStatement proxyStatement, ResultSet resultSet) {
        return new HikariProxyResultSet(proxyConnection, proxyStatement, resultSet);
    }

    static DatabaseMetaData getProxyDatabaseMetaData(ProxyConnection proxyConnection, DatabaseMetaData databaseMetaData) {
        return new HikariProxyDatabaseMetaData(proxyConnection, databaseMetaData);
    }
}

