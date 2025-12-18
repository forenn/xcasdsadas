/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterType;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.AbstractMultiServerCluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ClusterableServerFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordInitializer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordMonitor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordMonitorFactory;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ThreadLocalRandom;

public final class DnsMultiServerCluster
extends AbstractMultiServerCluster {
    private final DnsSrvRecordMonitor dnsSrvRecordMonitor;
    private volatile MongoException srvResolutionException;

    public DnsMultiServerCluster(ClusterId clusterId, ClusterSettings settings, ClusterableServerFactory serverFactory, DnsSrvRecordMonitorFactory dnsSrvRecordMonitorFactory) {
        super(clusterId, settings, serverFactory);
        this.dnsSrvRecordMonitor = dnsSrvRecordMonitorFactory.create(Assertions.assertNotNull(settings.getSrvHost()), settings.getSrvServiceName(), new DnsSrvRecordInitializer(){
            private volatile boolean initialized;

            @Override
            public void initialize(Collection<ServerAddress> hosts) {
                DnsMultiServerCluster.this.srvResolutionException = null;
                if (!this.initialized) {
                    this.initialized = true;
                    DnsMultiServerCluster.this.initialize(this.applySrvMaxHosts(hosts));
                } else {
                    DnsMultiServerCluster.this.onChange(this.applySrvMaxHosts(hosts));
                }
            }

            private Collection<ServerAddress> applySrvMaxHosts(Collection<ServerAddress> hosts) {
                Collection<ServerAddress> newHosts = hosts;
                Integer srvMaxHosts = DnsMultiServerCluster.this.getSettings().getSrvMaxHosts();
                if (srvMaxHosts != null && srvMaxHosts > 0 && srvMaxHosts < hosts.size()) {
                    ArrayList<ServerAddress> newHostsList = new ArrayList<ServerAddress>(hosts);
                    Collections.shuffle(newHostsList, ThreadLocalRandom.current());
                    newHosts = newHostsList.subList(0, srvMaxHosts);
                }
                return newHosts;
            }

            @Override
            public void initialize(MongoException initializationException) {
                if (!this.initialized) {
                    DnsMultiServerCluster.this.srvResolutionException = initializationException;
                    DnsMultiServerCluster.this.initialize(Collections.emptyList());
                }
            }

            @Override
            public ClusterType getClusterType() {
                return DnsMultiServerCluster.this.getClusterType();
            }
        });
        this.dnsSrvRecordMonitor.start();
    }

    @Override
    @Nullable
    protected MongoException getSrvResolutionException() {
        return this.srvResolutionException;
    }

    @Override
    public void close() {
        if (this.dnsSrvRecordMonitor != null) {
            this.dnsSrvRecordMonitor.close();
        }
        super.close();
    }
}

