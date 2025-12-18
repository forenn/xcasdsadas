/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.LoggerSettings;
import cc.dreamcode.witch.libs.com.mongodb.MongoCompressor;
import cc.dreamcode.witch.libs.com.mongodb.MongoCredential;
import cc.dreamcode.witch.libs.com.mongodb.MongoDriverInformation;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionPoolSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerSettings;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandListener;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Cluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServerFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultConnectionFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultConnectionPool;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnectionPoolSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalStreamConnectionFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.LoadBalancedServer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MongoCredentialWithCache;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.StreamFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.event.EventListenerHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.inject.EmptyProvider;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.List;

@ThreadSafe
public class LoadBalancedClusterableServerFactory
implements ClusterableServerFactory {
    private final ServerSettings serverSettings;
    private final ConnectionPoolSettings connectionPoolSettings;
    private final InternalConnectionPoolSettings internalConnectionPoolSettings;
    private final StreamFactory streamFactory;
    private final MongoCredentialWithCache credential;
    private final LoggerSettings loggerSettings;
    private final CommandListener commandListener;
    private final String applicationName;
    private final MongoDriverInformation mongoDriverInformation;
    private final List<MongoCompressor> compressorList;
    private final ServerApi serverApi;

    public LoadBalancedClusterableServerFactory(ServerSettings serverSettings, ConnectionPoolSettings connectionPoolSettings, InternalConnectionPoolSettings internalConnectionPoolSettings, StreamFactory streamFactory, @Nullable MongoCredential credential, LoggerSettings loggerSettings, @Nullable CommandListener commandListener, @Nullable String applicationName, MongoDriverInformation mongoDriverInformation, List<MongoCompressor> compressorList, @Nullable ServerApi serverApi) {
        this.serverSettings = serverSettings;
        this.connectionPoolSettings = connectionPoolSettings;
        this.internalConnectionPoolSettings = internalConnectionPoolSettings;
        this.streamFactory = streamFactory;
        this.credential = credential == null ? null : new MongoCredentialWithCache(credential);
        this.loggerSettings = loggerSettings;
        this.commandListener = commandListener;
        this.applicationName = applicationName;
        this.mongoDriverInformation = mongoDriverInformation;
        this.compressorList = compressorList;
        this.serverApi = serverApi;
    }

    @Override
    public ClusterableServer create(Cluster cluster, ServerAddress serverAddress) {
        DefaultConnectionPool connectionPool = new DefaultConnectionPool(new ServerId(cluster.getClusterId(), serverAddress), new InternalStreamConnectionFactory(ClusterConnectionMode.LOAD_BALANCED, this.streamFactory, this.credential, this.applicationName, this.mongoDriverInformation, this.compressorList, this.loggerSettings, this.commandListener, this.serverApi), this.connectionPoolSettings, this.internalConnectionPoolSettings, EmptyProvider.instance());
        connectionPool.ready();
        return new LoadBalancedServer(new ServerId(cluster.getClusterId(), serverAddress), connectionPool, new DefaultConnectionFactory(), EventListenerHelper.singleServerListener(this.serverSettings), cluster.getClock());
    }

    @Override
    public ServerSettings getSettings() {
        return this.serverSettings;
    }
}

