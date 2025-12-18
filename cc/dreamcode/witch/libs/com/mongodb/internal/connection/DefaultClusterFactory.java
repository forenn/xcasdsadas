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
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionPoolSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerSettings;
import cc.dreamcode.witch.libs.com.mongodb.event.ClusterListener;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandListener;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerListener;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerMonitorListener;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AsynchronousClusterEventListener;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Cluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultClusterableServerFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultDnsSrvRecordMonitorFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsMultiServerCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.FaasEnvironment;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnectionPoolSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.LoadBalancedCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.LoadBalancedClusterableServerFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MultiServerCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SingleServerCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.StreamFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Logger;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Loggers;
import cc.dreamcode.witch.libs.com.mongodb.internal.event.EventListenerHelper;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.DnsClient;
import java.util.Collections;
import java.util.List;

public final class DefaultClusterFactory {
    private static final Logger LOGGER = Loggers.getLogger("client");

    public Cluster createCluster(ClusterSettings originalClusterSettings, ServerSettings originalServerSettings, ConnectionPoolSettings connectionPoolSettings, InternalConnectionPoolSettings internalConnectionPoolSettings, StreamFactory streamFactory, StreamFactory heartbeatStreamFactory, @Nullable MongoCredential credential, LoggerSettings loggerSettings, @Nullable CommandListener commandListener, @Nullable String applicationName, @Nullable MongoDriverInformation mongoDriverInformation, List<MongoCompressor> compressorList, @Nullable ServerApi serverApi, @Nullable DnsClient dnsClient) {
        ServerSettings serverSettings;
        ClusterSettings clusterSettings;
        this.detectAndLogClusterEnvironment(originalClusterSettings);
        ClusterId clusterId = new ClusterId(applicationName);
        if (this.noClusterEventListeners(originalClusterSettings, originalServerSettings)) {
            clusterSettings = ClusterSettings.builder(originalClusterSettings).clusterListenerList(Collections.singletonList(EventListenerHelper.NO_OP_CLUSTER_LISTENER)).build();
            serverSettings = ServerSettings.builder(originalServerSettings).serverListenerList(Collections.singletonList(EventListenerHelper.NO_OP_SERVER_LISTENER)).serverMonitorListenerList(Collections.singletonList(EventListenerHelper.NO_OP_SERVER_MONITOR_LISTENER)).build();
        } else {
            AsynchronousClusterEventListener clusterEventListener = AsynchronousClusterEventListener.startNew(clusterId, DefaultClusterFactory.getClusterListener(originalClusterSettings), DefaultClusterFactory.getServerListener(originalServerSettings), DefaultClusterFactory.getServerMonitorListener(originalServerSettings));
            clusterSettings = ClusterSettings.builder(originalClusterSettings).clusterListenerList(Collections.singletonList(clusterEventListener)).build();
            serverSettings = ServerSettings.builder(originalServerSettings).serverListenerList(Collections.singletonList(clusterEventListener)).serverMonitorListenerList(Collections.singletonList(clusterEventListener)).build();
        }
        DefaultDnsSrvRecordMonitorFactory dnsSrvRecordMonitorFactory = new DefaultDnsSrvRecordMonitorFactory(clusterId, serverSettings, dnsClient);
        if (clusterSettings.getMode() == ClusterConnectionMode.LOAD_BALANCED) {
            LoadBalancedClusterableServerFactory serverFactory = new LoadBalancedClusterableServerFactory(serverSettings, connectionPoolSettings, internalConnectionPoolSettings, streamFactory, credential, loggerSettings, commandListener, applicationName, mongoDriverInformation != null ? mongoDriverInformation : MongoDriverInformation.builder().build(), compressorList, serverApi);
            return new LoadBalancedCluster(clusterId, clusterSettings, serverFactory, dnsSrvRecordMonitorFactory);
        }
        DefaultClusterableServerFactory serverFactory = new DefaultClusterableServerFactory(serverSettings, connectionPoolSettings, internalConnectionPoolSettings, streamFactory, heartbeatStreamFactory, credential, loggerSettings, commandListener, applicationName, mongoDriverInformation != null ? mongoDriverInformation : MongoDriverInformation.builder().build(), compressorList, serverApi, FaasEnvironment.getFaasEnvironment() != FaasEnvironment.UNKNOWN);
        if (clusterSettings.getMode() == ClusterConnectionMode.SINGLE) {
            return new SingleServerCluster(clusterId, clusterSettings, serverFactory);
        }
        if (clusterSettings.getMode() == ClusterConnectionMode.MULTIPLE) {
            if (clusterSettings.getSrvHost() == null) {
                return new MultiServerCluster(clusterId, clusterSettings, serverFactory);
            }
            return new DnsMultiServerCluster(clusterId, clusterSettings, serverFactory, dnsSrvRecordMonitorFactory);
        }
        throw new UnsupportedOperationException("Unsupported cluster mode: " + (Object)((Object)clusterSettings.getMode()));
    }

    private boolean noClusterEventListeners(ClusterSettings clusterSettings, ServerSettings serverSettings) {
        return clusterSettings.getClusterListeners().isEmpty() && serverSettings.getServerListeners().isEmpty() && serverSettings.getServerMonitorListeners().isEmpty();
    }

    private static ClusterListener getClusterListener(ClusterSettings clusterSettings) {
        return clusterSettings.getClusterListeners().size() == 0 ? EventListenerHelper.NO_OP_CLUSTER_LISTENER : EventListenerHelper.clusterListenerMulticaster(clusterSettings.getClusterListeners());
    }

    private static ServerListener getServerListener(ServerSettings serverSettings) {
        return serverSettings.getServerListeners().size() == 0 ? EventListenerHelper.NO_OP_SERVER_LISTENER : EventListenerHelper.serverListenerMulticaster(serverSettings.getServerListeners());
    }

    private static ServerMonitorListener getServerMonitorListener(ServerSettings serverSettings) {
        return serverSettings.getServerMonitorListeners().size() == 0 ? EventListenerHelper.NO_OP_SERVER_MONITOR_LISTENER : EventListenerHelper.serverMonitorListenerMulticaster(serverSettings.getServerMonitorListeners());
    }

    public void detectAndLogClusterEnvironment(ClusterSettings clusterSettings) {
        String srvHost = clusterSettings.getSrvHost();
        ClusterEnvironment clusterEnvironment = srvHost != null ? ClusterEnvironment.detectCluster(srvHost) : ClusterEnvironment.detectCluster((String[])clusterSettings.getHosts().stream().map(ServerAddress::getHost).toArray(String[]::new));
        if (clusterEnvironment != null) {
            LOGGER.info(String.format("You appear to be connected to a %s cluster. For more information regarding feature compatibility and support please visit %s", clusterEnvironment.clusterProductName, clusterEnvironment.documentationUrl));
        }
    }

    static enum ClusterEnvironment {
        AZURE("https://www.mongodb.com/supportability/cosmosdb", "CosmosDB", ".cosmos.azure.com"),
        AWS("https://www.mongodb.com/supportability/documentdb", "DocumentDB", ".docdb.amazonaws.com", ".docdb-elastic.amazonaws.com");

        private final String documentationUrl;
        private final String clusterProductName;
        private final String[] hostSuffixes;

        private ClusterEnvironment(String url, String name, String ... hostSuffixes) {
            this.hostSuffixes = hostSuffixes;
            this.documentationUrl = url;
            this.clusterProductName = name;
        }

        @Nullable
        public static ClusterEnvironment detectCluster(String ... hosts) {
            for (String host : hosts) {
                for (ClusterEnvironment clusterEnvironment : ClusterEnvironment.values()) {
                    if (!clusterEnvironment.isExternalClusterProvider(host)) continue;
                    return clusterEnvironment;
                }
            }
            return null;
        }

        private boolean isExternalClusterProvider(String host) {
            for (String hostSuffix : this.hostSuffixes) {
                String lowerCaseHost = host.toLowerCase();
                if (!lowerCaseHost.endsWith(hostSuffix)) continue;
                return true;
            }
            return false;
        }
    }
}

