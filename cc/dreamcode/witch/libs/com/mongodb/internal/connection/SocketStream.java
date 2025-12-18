/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketOpenException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketReadException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.AsyncCompletionHandler;
import cc.dreamcode.witch.libs.com.mongodb.connection.ProxySettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.SocketSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.SslSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BufferProvider;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerAddressHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SocketStreamHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SocksSocket;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SslHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Stream;
import cc.dreamcode.witch.libs.com.mongodb.internal.thread.InterruptionUtil;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;
import cc.dreamcode.witch.libs.org.bson.ByteBuf;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public class SocketStream
implements Stream {
    private final ServerAddress address;
    private final InetAddressResolver inetAddressResolver;
    private final SocketSettings settings;
    private final SslSettings sslSettings;
    private final SocketFactory socketFactory;
    private final BufferProvider bufferProvider;
    private volatile Socket socket;
    private volatile OutputStream outputStream;
    private volatile InputStream inputStream;
    private volatile boolean isClosed;

    public SocketStream(ServerAddress address, InetAddressResolver inetAddressResolver, SocketSettings settings, SslSettings sslSettings, SocketFactory socketFactory, BufferProvider bufferProvider) {
        this.address = Assertions.notNull("address", address);
        this.settings = Assertions.notNull("settings", settings);
        this.sslSettings = Assertions.notNull("sslSettings", sslSettings);
        this.socketFactory = Assertions.notNull("socketFactory", socketFactory);
        this.bufferProvider = Assertions.notNull("bufferProvider", bufferProvider);
        this.inetAddressResolver = inetAddressResolver;
    }

    @Override
    public void open() {
        try {
            this.socket = this.initializeSocket();
            this.outputStream = this.socket.getOutputStream();
            this.inputStream = this.socket.getInputStream();
        } catch (IOException e) {
            this.close();
            throw InterruptionUtil.translateInterruptedException(e, "Interrupted while connecting").orElseThrow(() -> new MongoSocketOpenException("Exception opening socket", this.getAddress(), (Throwable)e));
        }
    }

    protected Socket initializeSocket() throws IOException {
        ProxySettings proxySettings = this.settings.getProxySettings();
        if (proxySettings.isProxyEnabled()) {
            if (this.sslSettings.isEnabled()) {
                Assertions.assertTrue(this.socketFactory instanceof SSLSocketFactory);
                SSLSocketFactory sslSocketFactory = (SSLSocketFactory)this.socketFactory;
                return this.initializeSslSocketOverSocksProxy(sslSocketFactory);
            }
            return this.initializeSocketOverSocksProxy();
        }
        Iterator<InetSocketAddress> inetSocketAddresses = ServerAddressHelper.getSocketAddresses(this.address, this.inetAddressResolver).iterator();
        while (inetSocketAddresses.hasNext()) {
            Socket socket = this.socketFactory.createSocket();
            try {
                SocketStreamHelper.initialize(socket, inetSocketAddresses.next(), this.settings, this.sslSettings);
                return socket;
            } catch (SocketTimeoutException e) {
                if (inetSocketAddresses.hasNext()) continue;
                throw e;
            }
        }
        throw new MongoSocketException("Exception opening socket", this.getAddress());
    }

    private SSLSocket initializeSslSocketOverSocksProxy(SSLSocketFactory sslSocketFactory) throws IOException {
        String serverHost = this.address.getHost();
        int serverPort = this.address.getPort();
        SocksSocket socksProxy = new SocksSocket(this.settings.getProxySettings());
        SocketStreamHelper.configureSocket(socksProxy, this.settings);
        InetSocketAddress inetSocketAddress = SocketStream.toSocketAddress(serverHost, serverPort);
        socksProxy.connect(inetSocketAddress, this.settings.getConnectTimeout(TimeUnit.MILLISECONDS));
        SSLSocket sslSocket = (SSLSocket)sslSocketFactory.createSocket(socksProxy, serverHost, serverPort, true);
        SslHelper.configureSslSocket(sslSocket, this.sslSettings, inetSocketAddress);
        return sslSocket;
    }

    private static InetSocketAddress toSocketAddress(String serverHost, int serverPort) {
        return InetSocketAddress.createUnresolved(serverHost, serverPort);
    }

    private Socket initializeSocketOverSocksProxy() throws IOException {
        Socket createdSocket = this.socketFactory.createSocket();
        SocketStreamHelper.configureSocket(createdSocket, this.settings);
        SocksSocket socksProxy = new SocksSocket(createdSocket, this.settings.getProxySettings());
        socksProxy.connect(SocketStream.toSocketAddress(this.address.getHost(), this.address.getPort()), this.settings.getConnectTimeout(TimeUnit.MILLISECONDS));
        return socksProxy;
    }

    @Override
    public ByteBuf getBuffer(int size) {
        return this.bufferProvider.getBuffer(size);
    }

    @Override
    public void write(List<ByteBuf> buffers) throws IOException {
        for (ByteBuf cur : buffers) {
            this.outputStream.write(cur.array(), 0, cur.limit());
        }
    }

    @Override
    public ByteBuf read(int numBytes) throws IOException {
        ByteBuf buffer = this.bufferProvider.getBuffer(numBytes);
        try {
            int bytesRead;
            byte[] bytes = buffer.array();
            for (int totalBytesRead = 0; totalBytesRead < buffer.limit(); totalBytesRead += bytesRead) {
                bytesRead = this.inputStream.read(bytes, totalBytesRead, buffer.limit() - totalBytesRead);
                if (bytesRead != -1) continue;
                throw new MongoSocketReadException("Prematurely reached end of stream", this.getAddress());
            }
            return buffer;
        } catch (Exception e) {
            buffer.release();
            throw e;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ByteBuf read(int numBytes, int additionalTimeout) throws IOException {
        int curTimeout = this.socket.getSoTimeout();
        if (curTimeout > 0 && additionalTimeout > 0) {
            this.socket.setSoTimeout(curTimeout + additionalTimeout);
        }
        try {
            ByteBuf byteBuf = this.read(numBytes);
            return byteBuf;
        } finally {
            if (!this.socket.isClosed()) {
                this.socket.setSoTimeout(curTimeout);
            }
        }
    }

    @Override
    public void openAsync(AsyncCompletionHandler<Void> handler) {
        throw new UnsupportedOperationException(this.getClass() + " does not support asynchronous operations.");
    }

    @Override
    public void writeAsync(List<ByteBuf> buffers, AsyncCompletionHandler<Void> handler) {
        throw new UnsupportedOperationException(this.getClass() + " does not support asynchronous operations.");
    }

    @Override
    public void readAsync(int numBytes, AsyncCompletionHandler<ByteBuf> handler) {
        throw new UnsupportedOperationException(this.getClass() + " does not support asynchronous operations.");
    }

    @Override
    public ServerAddress getAddress() {
        return this.address;
    }

    SocketSettings getSettings() {
        return this.settings;
    }

    @Override
    public void close() {
        try {
            this.isClosed = true;
            if (this.socket != null) {
                this.socket.close();
            }
        } catch (IOException | RuntimeException exception) {
            // empty catch block
        }
    }

    @Override
    public boolean isClosed() {
        return this.isClosed;
    }
}

