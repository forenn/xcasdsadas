/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.UnixServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.SocketSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.SslSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BufferProvider;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.PowerOfTwoBufferPool;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SocketStream;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Stream;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.StreamFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.UnixSocketChannelStream;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;

public class SocketStreamFactory
implements StreamFactory {
    private final InetAddressResolver inetAddressResolver;
    private final SocketSettings settings;
    private final SslSettings sslSettings;
    private final BufferProvider bufferProvider = PowerOfTwoBufferPool.DEFAULT;

    public SocketStreamFactory(InetAddressResolver inetAddressResolver, SocketSettings settings, SslSettings sslSettings) {
        this.inetAddressResolver = inetAddressResolver;
        this.settings = Assertions.notNull("settings", settings);
        this.sslSettings = Assertions.notNull("sslSettings", sslSettings);
    }

    @Override
    public Stream create(ServerAddress serverAddress) {
        SocketStream stream;
        if (serverAddress instanceof UnixServerAddress) {
            if (this.sslSettings.isEnabled()) {
                throw new MongoClientException("Socket based connections do not support ssl");
            }
            stream = new UnixSocketChannelStream((UnixServerAddress)serverAddress, this.settings, this.sslSettings, this.bufferProvider);
        } else {
            stream = this.sslSettings.isEnabled() ? new SocketStream(serverAddress, this.inetAddressResolver, this.settings, this.sslSettings, this.getSslContext().getSocketFactory(), this.bufferProvider) : new SocketStream(serverAddress, this.inetAddressResolver, this.settings, this.sslSettings, SocketFactory.getDefault(), this.bufferProvider);
        }
        return stream;
    }

    private SSLContext getSslContext() {
        try {
            return Optional.ofNullable(this.sslSettings.getContext()).orElse(SSLContext.getDefault());
        } catch (NoSuchAlgorithmException e) {
            throw new MongoClientException("Unable to create default SSLContext", e);
        }
    }
}

