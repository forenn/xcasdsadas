/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.MongoInterruptedException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterConnectionMode;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerSettings;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatFailedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatStartedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatSucceededEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerMonitorListener;
import cc.dreamcode.witch.libs.com.mongodb.internal.Locks;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandMessage;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DescriptionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ExponentiallyWeightedMovingAverage;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnectionFactory;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.MessageSettings;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.NoOpSessionContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SdamServerDescriptionManager;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerDescriptionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Logger;
import cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging.Loggers;
import cc.dreamcode.witch.libs.com.mongodb.internal.event.EventListenerHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.inject.Provider;
import cc.dreamcode.witch.libs.com.mongodb.internal.validator.NoOpFieldNameValidator;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonBoolean;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@ThreadSafe
class DefaultServerMonitor
implements cc.dreamcode.witch.libs.com.mongodb.internal.connection.ServerMonitor {
    private static final Logger LOGGER = Loggers.getLogger("cluster");
    private final ServerId serverId;
    private final ServerMonitorListener serverMonitorListener;
    private final Provider<SdamServerDescriptionManager> sdamProvider;
    private final InternalConnectionFactory internalConnectionFactory;
    private final ClusterConnectionMode clusterConnectionMode;
    @Nullable
    private final ServerApi serverApi;
    private final boolean isFunctionAsAServiceEnvironment;
    private final ServerSettings serverSettings;
    private final ServerMonitor monitor;
    @Nullable
    private RoundTripTimeMonitor roundTripTimeMonitor;
    private final ExponentiallyWeightedMovingAverage averageRoundTripTime = new ExponentiallyWeightedMovingAverage(0.2);
    private final Lock lock = new ReentrantLock();
    private final Condition condition = this.lock.newCondition();
    private volatile boolean isClosed;

    DefaultServerMonitor(ServerId serverId, ServerSettings serverSettings, InternalConnectionFactory internalConnectionFactory, ClusterConnectionMode clusterConnectionMode, @Nullable ServerApi serverApi, boolean isFunctionAsAServiceEnvironment, Provider<SdamServerDescriptionManager> sdamProvider) {
        this.serverSettings = Assertions.notNull("serverSettings", serverSettings);
        this.serverId = Assertions.notNull("serverId", serverId);
        this.serverMonitorListener = EventListenerHelper.singleServerMonitorListener(serverSettings);
        this.internalConnectionFactory = Assertions.notNull("internalConnectionFactory", internalConnectionFactory);
        this.clusterConnectionMode = Assertions.notNull("clusterConnectionMode", clusterConnectionMode);
        this.serverApi = serverApi;
        this.isFunctionAsAServiceEnvironment = isFunctionAsAServiceEnvironment;
        this.sdamProvider = sdamProvider;
        this.monitor = new ServerMonitor();
        this.roundTripTimeMonitor = null;
        this.isClosed = false;
    }

    @Override
    public void start() {
        this.monitor.start();
    }

    private void ensureRoundTripTimeMonitorStarted() {
        Locks.withLock(this.lock, () -> {
            if (!this.isClosed && this.roundTripTimeMonitor == null) {
                this.roundTripTimeMonitor = new RoundTripTimeMonitor();
                this.roundTripTimeMonitor.start();
            }
        });
    }

    @Override
    public void connect() {
        Locks.withLock(this.lock, this.condition::signal);
    }

    @Override
    public void close() {
        Locks.withLock(this.lock, () -> {
            this.isClosed = true;
            try (ServerMonitor ignoredAutoClosed = this.monitor;){
                RoundTripTimeMonitor ignoredAutoClose2 = this.roundTripTimeMonitor;
                if (ignoredAutoClose2 != null) {
                    ignoredAutoClose2.close();
                }
            }
        });
    }

    @Override
    public void cancelCurrentCheck() {
        this.monitor.cancelCurrentCheck();
    }

    static boolean shouldLogStageChange(ServerDescription previous, ServerDescription current) {
        String thatExceptionMessage;
        Class<?> thatExceptionClass;
        if (previous.isOk() != current.isOk()) {
            return true;
        }
        if (!previous.getAddress().equals(current.getAddress())) {
            return true;
        }
        String previousCanonicalAddress = previous.getCanonicalAddress();
        if (previousCanonicalAddress != null ? !previousCanonicalAddress.equals(current.getCanonicalAddress()) : current.getCanonicalAddress() != null) {
            return true;
        }
        if (!previous.getHosts().equals(current.getHosts())) {
            return true;
        }
        if (!previous.getArbiters().equals(current.getArbiters())) {
            return true;
        }
        if (!previous.getPassives().equals(current.getPassives())) {
            return true;
        }
        String previousPrimary = previous.getPrimary();
        if (previousPrimary != null ? !previousPrimary.equals(current.getPrimary()) : current.getPrimary() != null) {
            return true;
        }
        String previousSetName = previous.getSetName();
        if (previousSetName != null ? !previousSetName.equals(current.getSetName()) : current.getSetName() != null) {
            return true;
        }
        if (previous.getState() != current.getState()) {
            return true;
        }
        if (!previous.getTagSet().equals(current.getTagSet())) {
            return true;
        }
        if (previous.getType() != current.getType()) {
            return true;
        }
        if (previous.getMaxWireVersion() != current.getMaxWireVersion()) {
            return true;
        }
        ObjectId previousElectionId = previous.getElectionId();
        if (previousElectionId != null ? !previousElectionId.equals(current.getElectionId()) : current.getElectionId() != null) {
            return true;
        }
        Integer setVersion = previous.getSetVersion();
        if (setVersion != null ? !setVersion.equals(current.getSetVersion()) : current.getSetVersion() != null) {
            return true;
        }
        Throwable previousException = previous.getException();
        Throwable currentException = current.getException();
        Class<?> thisExceptionClass = previousException != null ? previousException.getClass() : null;
        Class<?> clazz = thatExceptionClass = currentException != null ? currentException.getClass() : null;
        if (!Objects.equals(thisExceptionClass, thatExceptionClass)) {
            return true;
        }
        String thisExceptionMessage = previousException != null ? previousException.getMessage() : null;
        String string = thatExceptionMessage = currentException != null ? currentException.getMessage() : null;
        return !Objects.equals(thisExceptionMessage, thatExceptionMessage);
    }

    private void waitForNext() throws InterruptedException {
        Thread.sleep(this.serverSettings.getHeartbeatFrequency(TimeUnit.MILLISECONDS));
    }

    private String getHandshakeCommandName(ServerDescription serverDescription) {
        return serverDescription.isHelloOk() ? "hello" : "isMaster";
    }

    class ServerMonitor
    extends Thread
    implements AutoCloseable {
        private volatile InternalConnection connection;
        private volatile boolean currentCheckCancelled;

        ServerMonitor() {
            super("cluster-" + DefaultServerMonitor.this.serverId.getClusterId() + "-" + DefaultServerMonitor.this.serverId.getAddress());
            this.connection = null;
            this.setDaemon(true);
        }

        @Override
        public void close() {
            this.interrupt();
            InternalConnection connection = this.connection;
            if (connection != null) {
                connection.close();
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void run() {
            ServerDescription currentServerDescription = ServerDescriptionHelper.unknownConnectingServerDescription(DefaultServerMonitor.this.serverId, null);
            try {
                while (!DefaultServerMonitor.this.isClosed) {
                    ServerDescription previousServerDescription = currentServerDescription;
                    boolean shouldStreamResponses = this.shouldStreamResponses(currentServerDescription = this.lookupServerDescription(currentServerDescription));
                    if (shouldStreamResponses) {
                        DefaultServerMonitor.this.ensureRoundTripTimeMonitorStarted();
                    }
                    if (DefaultServerMonitor.this.isClosed) continue;
                    if (this.currentCheckCancelled) {
                        this.waitForNext();
                        this.currentCheckCancelled = false;
                        continue;
                    }
                    this.logStateChange(previousServerDescription, currentServerDescription);
                    ((SdamServerDescriptionManager)DefaultServerMonitor.this.sdamProvider.get()).update(currentServerDescription);
                    if (shouldStreamResponses && currentServerDescription.getType() != ServerType.UNKNOWN || this.connection != null && this.connection.hasMoreToCome() || currentServerDescription.getException() instanceof MongoSocketException && previousServerDescription.getType() != ServerType.UNKNOWN) continue;
                    this.waitForNext();
                }
            } catch (MongoInterruptedException | InterruptedException previousServerDescription) {
            } catch (RuntimeException e) {
                LOGGER.error(String.format("Server monitor for %s exiting with exception", DefaultServerMonitor.this.serverId), e);
            } finally {
                if (this.connection != null) {
                    this.connection.close();
                }
            }
        }

        private ServerDescription lookupServerDescription(ServerDescription currentServerDescription) {
            try {
                if (this.connection == null || this.connection.isClosed()) {
                    this.currentCheckCancelled = false;
                    InternalConnection newConnection = DefaultServerMonitor.this.internalConnectionFactory.create(DefaultServerMonitor.this.serverId);
                    newConnection.open();
                    this.connection = newConnection;
                    DefaultServerMonitor.this.averageRoundTripTime.addSample(this.connection.getInitialServerDescription().getRoundTripTimeNanos());
                    return this.connection.getInitialServerDescription();
                }
                if (LOGGER.isDebugEnabled()) {
                    LOGGER.debug(String.format("Checking status of %s", DefaultServerMonitor.this.serverId.getAddress()));
                }
                boolean shouldStreamResponses = this.shouldStreamResponses(currentServerDescription);
                DefaultServerMonitor.this.serverMonitorListener.serverHearbeatStarted(new ServerHeartbeatStartedEvent(this.connection.getDescription().getConnectionId(), shouldStreamResponses));
                long start = System.nanoTime();
                try {
                    NoOpSessionContext sessionContext = NoOpSessionContext.INSTANCE;
                    if (!this.connection.hasMoreToCome()) {
                        BsonDocument helloDocument = new BsonDocument(DefaultServerMonitor.this.getHandshakeCommandName(currentServerDescription), new BsonInt32(1)).append("helloOk", BsonBoolean.TRUE);
                        if (shouldStreamResponses) {
                            helloDocument.append("topologyVersion", Assertions.assertNotNull(currentServerDescription.getTopologyVersion()).asDocument());
                            helloDocument.append("maxAwaitTimeMS", new BsonInt64(DefaultServerMonitor.this.serverSettings.getHeartbeatFrequency(TimeUnit.MILLISECONDS)));
                        }
                        this.connection.send(this.createCommandMessage(helloDocument, this.connection, currentServerDescription), new BsonDocumentCodec(), sessionContext);
                    }
                    BsonDocument helloResult = shouldStreamResponses ? this.connection.receive(new BsonDocumentCodec(), sessionContext, Math.toIntExact(DefaultServerMonitor.this.serverSettings.getHeartbeatFrequency(TimeUnit.MILLISECONDS))) : this.connection.receive(new BsonDocumentCodec(), sessionContext);
                    long elapsedTimeNanos = System.nanoTime() - start;
                    if (!shouldStreamResponses) {
                        DefaultServerMonitor.this.averageRoundTripTime.addSample(elapsedTimeNanos);
                    }
                    DefaultServerMonitor.this.serverMonitorListener.serverHeartbeatSucceeded(new ServerHeartbeatSucceededEvent(this.connection.getDescription().getConnectionId(), helloResult, elapsedTimeNanos, shouldStreamResponses));
                    return DescriptionHelper.createServerDescription(DefaultServerMonitor.this.serverId.getAddress(), helloResult, DefaultServerMonitor.this.averageRoundTripTime.getAverage());
                } catch (Exception e) {
                    DefaultServerMonitor.this.serverMonitorListener.serverHeartbeatFailed(new ServerHeartbeatFailedEvent(this.connection.getDescription().getConnectionId(), System.nanoTime() - start, shouldStreamResponses, e));
                    throw e;
                }
            } catch (Throwable t) {
                DefaultServerMonitor.this.averageRoundTripTime.reset();
                InternalConnection localConnection = Locks.withLock(DefaultServerMonitor.this.lock, () -> {
                    InternalConnection result = this.connection;
                    this.connection = null;
                    return result;
                });
                if (localConnection != null) {
                    localConnection.close();
                }
                return ServerDescriptionHelper.unknownConnectingServerDescription(DefaultServerMonitor.this.serverId, t);
            }
        }

        private boolean shouldStreamResponses(ServerDescription currentServerDescription) {
            boolean serverSupportsStreaming = currentServerDescription.getTopologyVersion() != null;
            switch (DefaultServerMonitor.this.serverSettings.getServerMonitoringMode()) {
                case STREAM: {
                    return serverSupportsStreaming;
                }
                case POLL: {
                    return false;
                }
                case AUTO: {
                    return !DefaultServerMonitor.this.isFunctionAsAServiceEnvironment && serverSupportsStreaming;
                }
            }
            throw Assertions.fail();
        }

        private CommandMessage createCommandMessage(BsonDocument command, InternalConnection connection, ServerDescription currentServerDescription) {
            return new CommandMessage(new MongoNamespace("admin", "$cmd"), command, new NoOpFieldNameValidator(), ReadPreference.primary(), MessageSettings.builder().maxWireVersion(connection.getDescription().getMaxWireVersion()).build(), this.shouldStreamResponses(currentServerDescription), DefaultServerMonitor.this.clusterConnectionMode, DefaultServerMonitor.this.serverApi);
        }

        private void logStateChange(ServerDescription previousServerDescription, ServerDescription currentServerDescription) {
            if (DefaultServerMonitor.shouldLogStageChange(previousServerDescription, currentServerDescription)) {
                if (currentServerDescription.getException() != null) {
                    LOGGER.info(String.format("Exception in monitor thread while connecting to server %s", DefaultServerMonitor.this.serverId.getAddress()), Assertions.assertNotNull(currentServerDescription.getException()));
                } else {
                    LOGGER.info(String.format("Monitor thread successfully connected to server with description %s", currentServerDescription));
                }
            }
        }

        private void waitForNext() throws InterruptedException {
            long millisToSleep;
            long minimumNanosToWait;
            long timeWaiting;
            long timeRemaining = this.waitForSignalOrTimeout();
            if (timeRemaining > 0L && (timeWaiting = DefaultServerMonitor.this.serverSettings.getHeartbeatFrequency(TimeUnit.NANOSECONDS) - timeRemaining) < (minimumNanosToWait = DefaultServerMonitor.this.serverSettings.getMinHeartbeatFrequency(TimeUnit.NANOSECONDS)) && (millisToSleep = TimeUnit.MILLISECONDS.convert(minimumNanosToWait - timeWaiting, TimeUnit.NANOSECONDS)) > 0L) {
                Thread.sleep(millisToSleep);
            }
        }

        private long waitForSignalOrTimeout() throws InterruptedException {
            return Locks.checkedWithLock(DefaultServerMonitor.this.lock, () -> DefaultServerMonitor.this.condition.awaitNanos(DefaultServerMonitor.this.serverSettings.getHeartbeatFrequency(TimeUnit.NANOSECONDS)));
        }

        public void cancelCurrentCheck() {
            InternalConnection localConnection = Locks.withLock(DefaultServerMonitor.this.lock, () -> {
                if (this.connection != null && !this.currentCheckCancelled) {
                    InternalConnection result = this.connection;
                    this.currentCheckCancelled = true;
                    return result;
                }
                return null;
            });
            if (localConnection != null) {
                localConnection.close();
            }
        }
    }

    private class RoundTripTimeMonitor
    extends Thread
    implements AutoCloseable {
        private volatile InternalConnection connection;

        RoundTripTimeMonitor() {
            super("cluster-rtt-" + DefaultServerMonitor.this.serverId.getClusterId() + "-" + DefaultServerMonitor.this.serverId.getAddress());
            this.connection = null;
            this.setDaemon(true);
        }

        @Override
        public void close() {
            this.interrupt();
            InternalConnection connection = this.connection;
            if (connection != null) {
                connection.close();
            }
        }

        @Override
        public void run() {
            try {
                while (!DefaultServerMonitor.this.isClosed) {
                    block10: {
                        try {
                            if (this.connection == null) {
                                this.initialize();
                            } else {
                                this.pingServer(this.connection);
                            }
                        } catch (Throwable t) {
                            if (this.connection == null) break block10;
                            this.connection.close();
                            this.connection = null;
                        }
                    }
                    DefaultServerMonitor.this.waitForNext();
                }
            } catch (InterruptedException interruptedException) {
            } finally {
                if (this.connection != null) {
                    this.connection.close();
                }
            }
        }

        private void initialize() {
            this.connection = null;
            this.connection = DefaultServerMonitor.this.internalConnectionFactory.create(DefaultServerMonitor.this.serverId);
            this.connection.open();
            DefaultServerMonitor.this.averageRoundTripTime.addSample(this.connection.getInitialServerDescription().getRoundTripTimeNanos());
        }

        private void pingServer(InternalConnection connection) {
            long start = System.nanoTime();
            CommandHelper.executeCommand("admin", new BsonDocument(DefaultServerMonitor.this.getHandshakeCommandName(connection.getInitialServerDescription()), new BsonInt32(1)), DefaultServerMonitor.this.clusterConnectionMode, DefaultServerMonitor.this.serverApi, connection);
            long elapsedTimeNanos = System.nanoTime() - start;
            DefaultServerMonitor.this.averageRoundTripTime.addSample(elapsedTimeNanos);
        }
    }
}

