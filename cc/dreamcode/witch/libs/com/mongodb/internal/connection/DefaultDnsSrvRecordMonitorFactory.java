/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultDnsSrvRecordMonitor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordInitializer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordMonitor;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordMonitorFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.dns.DefaultDnsResolver;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.DnsClient;
import java.util.concurrent.TimeUnit;

public class DefaultDnsSrvRecordMonitorFactory
implements DnsSrvRecordMonitorFactory {
    private static final long DEFAULT_RESCAN_FREQUENCY_MILLIS = 60000L;
    private final ClusterId clusterId;
    private final long noRecordsRescanFrequency;
    private final DnsClient dnsClient;

    public DefaultDnsSrvRecordMonitorFactory(ClusterId clusterId, ServerSettings serverSettings, @Nullable DnsClient dnsClient) {
        this.clusterId = clusterId;
        this.noRecordsRescanFrequency = serverSettings.getHeartbeatFrequency(TimeUnit.MILLISECONDS);
        this.dnsClient = dnsClient;
    }

    @Override
    public DnsSrvRecordMonitor create(String hostName, String srvServiceName, DnsSrvRecordInitializer dnsSrvRecordInitializer) {
        return new DefaultDnsSrvRecordMonitor(hostName, srvServiceName, 60000L, this.noRecordsRescanFrequency, dnsSrvRecordInitializer, this.clusterId, new DefaultDnsResolver(this.dnsClient));
    }
}

