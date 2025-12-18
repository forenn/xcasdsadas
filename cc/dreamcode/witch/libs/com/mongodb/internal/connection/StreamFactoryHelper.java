/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.connection.NettyTransportSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.TransportSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.StreamFactoryFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.netty.NettyStreamFactoryFactory;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;

public final class StreamFactoryHelper {
    public static StreamFactoryFactory getStreamFactoryFactoryFromSettings(TransportSettings transportSettings, InetAddressResolver inetAddressResolver) {
        if (transportSettings instanceof NettyTransportSettings) {
            return NettyStreamFactoryFactory.builder().applySettings((NettyTransportSettings)transportSettings).inetAddressResolver(inetAddressResolver).build();
        }
        throw new MongoClientException("Unsupported transport settings: " + transportSettings.getClass().getName());
    }

    private StreamFactoryHelper() {
    }
}

