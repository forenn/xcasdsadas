/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientSettings;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.UnixServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DefaultInetAddressResolver;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolverProvider;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.ServiceLoader;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public final class ServerAddressHelper {
    @Nullable
    private static final InetAddressResolver LOCATED_INET_ADDRESS_RESOLVER = StreamSupport.stream(ServiceLoader.load(InetAddressResolverProvider.class).spliterator(), false).findFirst().map(InetAddressResolverProvider::create).orElse(null);

    public static ServerAddress createServerAddress(String host) {
        return ServerAddressHelper.createServerAddress(host, ServerAddress.defaultPort());
    }

    public static ServerAddress createServerAddress(String host, int port) {
        if (host != null && host.endsWith(".sock")) {
            return new UnixServerAddress(host);
        }
        return new ServerAddress(host, port);
    }

    public static InetAddressResolver getInetAddressResolver(MongoClientSettings settings) {
        InetAddressResolver explicitInetAddressResolver = settings.getInetAddressResolver();
        if (explicitInetAddressResolver != null) {
            return explicitInetAddressResolver;
        }
        if (LOCATED_INET_ADDRESS_RESOLVER != null) {
            return LOCATED_INET_ADDRESS_RESOLVER;
        }
        return new DefaultInetAddressResolver();
    }

    public static List<InetSocketAddress> getSocketAddresses(ServerAddress serverAddress, InetAddressResolver resolver) {
        try {
            return resolver.lookupByName(serverAddress.getHost()).stream().map(inetAddress -> new InetSocketAddress((InetAddress)inetAddress, serverAddress.getPort())).collect(Collectors.toList());
        } catch (UnknownHostException e) {
            throw new MongoSocketException(e.getMessage(), serverAddress, (Throwable)e);
        }
    }

    private ServerAddressHelper() {
    }
}

