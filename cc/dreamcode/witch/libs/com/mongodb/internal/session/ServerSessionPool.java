/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.session;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.IgnorableRequestContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.StaticBindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Cluster;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.NoOpSessionContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.selector.ReadPreferenceServerSelector;
import cc.dreamcode.witch.libs.com.mongodb.internal.validator.NoOpFieldNameValidator;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.selector.ServerSelector;
import cc.dreamcode.witch.libs.com.mongodb.session.ServerSession;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonDocumentWriter;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.UuidRepresentation;
import cc.dreamcode.witch.libs.org.bson.codecs.BsonDocumentCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.UuidCodec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.LongAdder;

public class ServerSessionPool {
    private final ConcurrentLinkedDeque<ServerSessionImpl> available = new ConcurrentLinkedDeque();
    private final Cluster cluster;
    private final Clock clock;
    private volatile boolean closed;
    @Nullable
    private final ServerApi serverApi;
    private final LongAdder inUseCount = new LongAdder();

    public ServerSessionPool(Cluster cluster, @Nullable ServerApi serverApi) {
        this(cluster, serverApi, System::currentTimeMillis);
    }

    public ServerSessionPool(Cluster cluster, @Nullable ServerApi serverApi, Clock clock) {
        this.cluster = cluster;
        this.serverApi = serverApi;
        this.clock = clock;
    }

    public ServerSession get() {
        Assertions.isTrue("server session pool is open", !this.closed);
        ServerSessionImpl serverSession = this.available.pollLast();
        while (serverSession != null && this.shouldPrune(serverSession)) {
            serverSession.close();
            serverSession = this.available.pollLast();
        }
        if (serverSession == null) {
            serverSession = new ServerSessionImpl();
        }
        this.inUseCount.increment();
        return serverSession;
    }

    public void release(ServerSession serverSession) {
        this.inUseCount.decrement();
        ServerSessionImpl serverSessionImpl = (ServerSessionImpl)serverSession;
        if (serverSessionImpl.isMarkedDirty()) {
            serverSessionImpl.close();
        } else {
            this.available.addLast(serverSessionImpl);
        }
    }

    public long getInUseCount() {
        return this.inUseCount.sum();
    }

    public void close() {
        this.closed = true;
        this.endClosedSessions();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void endClosedSessions() {
        List<BsonDocument> identifiers = this.drainPool();
        if (identifiers.isEmpty()) {
            return;
        }
        final ReadPreference primaryPreferred = ReadPreference.primaryPreferred();
        final List<ServerDescription> primaryPreferredServers = new ReadPreferenceServerSelector(primaryPreferred).select(this.cluster.getCurrentDescription());
        if (primaryPreferredServers.isEmpty()) {
            return;
        }
        ReferenceCounted connection = null;
        try {
            StaticBindingContext context = new StaticBindingContext(NoOpSessionContext.INSTANCE, this.serverApi, IgnorableRequestContext.INSTANCE, new OperationContext());
            connection = this.cluster.selectServer(new ServerSelector(){

                @Override
                public List<ServerDescription> select(ClusterDescription clusterDescription) {
                    for (ServerDescription cur : clusterDescription.getServerDescriptions()) {
                        if (!cur.getAddress().equals(((ServerDescription)primaryPreferredServers.get(0)).getAddress())) continue;
                        return Collections.singletonList(cur);
                    }
                    return Collections.emptyList();
                }

                public String toString() {
                    return "ReadPreferenceServerSelector{readPreference=" + primaryPreferred + '}';
                }
            }, context.getOperationContext()).getServer().getConnection(context.getOperationContext());
            connection.command("admin", new BsonDocument("endSessions", new BsonArray(identifiers)), new NoOpFieldNameValidator(), ReadPreference.primaryPreferred(), new BsonDocumentCodec(), context);
        } catch (MongoException mongoException) {
        } finally {
            if (connection != null) {
                connection.release();
            }
        }
    }

    private List<BsonDocument> drainPool() {
        ArrayList<BsonDocument> identifiers = new ArrayList<BsonDocument>(this.available.size());
        ServerSessionImpl nextSession = this.available.pollFirst();
        while (nextSession != null) {
            identifiers.add(nextSession.getIdentifier());
            nextSession = this.available.pollFirst();
        }
        return identifiers;
    }

    private boolean shouldPrune(ServerSessionImpl serverSession) {
        long oneMinuteFromTimeout;
        Integer logicalSessionTimeoutMinutes = this.cluster.getCurrentDescription().getLogicalSessionTimeoutMinutes();
        if (logicalSessionTimeoutMinutes == null) {
            return false;
        }
        long currentTimeMillis = this.clock.millis();
        long timeSinceLastUse = currentTimeMillis - serverSession.getLastUsedAtMillis();
        return timeSinceLastUse > (oneMinuteFromTimeout = TimeUnit.MINUTES.toMillis(logicalSessionTimeoutMinutes - 1));
    }

    private BsonBinary createNewServerSessionIdentifier() {
        UuidCodec uuidCodec = new UuidCodec(UuidRepresentation.STANDARD);
        BsonDocument holder = new BsonDocument();
        BsonDocumentWriter bsonDocumentWriter = new BsonDocumentWriter(holder);
        bsonDocumentWriter.writeStartDocument();
        bsonDocumentWriter.writeName("id");
        uuidCodec.encode((BsonWriter)bsonDocumentWriter, UUID.randomUUID(), EncoderContext.builder().build());
        bsonDocumentWriter.writeEndDocument();
        return holder.getBinary("id");
    }

    static interface Clock {
        public long millis();
    }

    final class ServerSessionImpl
    implements ServerSession {
        private final BsonDocument identifier;
        private long transactionNumber = 0L;
        private volatile long lastUsedAtMillis = ServerSessionPool.access$000(ServerSessionPool.this).millis();
        private volatile boolean closed;
        private volatile boolean dirty = false;

        ServerSessionImpl() {
            this.identifier = new BsonDocument("id", ServerSessionPool.this.createNewServerSessionIdentifier());
        }

        void close() {
            this.closed = true;
        }

        long getLastUsedAtMillis() {
            return this.lastUsedAtMillis;
        }

        @Override
        public long getTransactionNumber() {
            return this.transactionNumber;
        }

        @Override
        public BsonDocument getIdentifier() {
            this.lastUsedAtMillis = ServerSessionPool.this.clock.millis();
            return this.identifier;
        }

        @Override
        public long advanceTransactionNumber() {
            ++this.transactionNumber;
            return this.transactionNumber;
        }

        @Override
        public boolean isClosed() {
            return this.closed;
        }

        @Override
        public void markDirty() {
            this.dirty = true;
        }

        @Override
        public boolean isMarkedDirty() {
            return this.dirty;
        }
    }
}

