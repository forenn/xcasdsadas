/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.connection;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerType;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Immutable
public class ConnectionDescription {
    @Nullable
    private final ObjectId serviceId;
    private final ConnectionId connectionId;
    private final int maxWireVersion;
    private final ServerType serverType;
    private final int maxBatchCount;
    private final int maxDocumentSize;
    private final int maxMessageSize;
    private final List<String> compressors;
    private final BsonArray saslSupportedMechanisms;
    private final Integer logicalSessionTimeoutMinutes;
    private static final int DEFAULT_MAX_MESSAGE_SIZE = 0x2000000;
    private static final int DEFAULT_MAX_WRITE_BATCH_SIZE = 512;

    public ConnectionDescription(ServerId serverId) {
        this(new ConnectionId(serverId), 0, ServerType.UNKNOWN, 512, ServerDescription.getDefaultMaxDocumentSize(), 0x2000000, Collections.emptyList());
    }

    public ConnectionDescription(ConnectionId connectionId, int maxWireVersion, ServerType serverType, int maxBatchCount, int maxDocumentSize, int maxMessageSize, List<String> compressors) {
        this(connectionId, maxWireVersion, serverType, maxBatchCount, maxDocumentSize, maxMessageSize, compressors, null);
    }

    public ConnectionDescription(ConnectionId connectionId, int maxWireVersion, ServerType serverType, int maxBatchCount, int maxDocumentSize, int maxMessageSize, List<String> compressors, @Nullable BsonArray saslSupportedMechanisms) {
        this(null, connectionId, maxWireVersion, serverType, maxBatchCount, maxDocumentSize, maxMessageSize, compressors, saslSupportedMechanisms);
    }

    public ConnectionDescription(ConnectionId connectionId, int maxWireVersion, ServerType serverType, int maxBatchCount, int maxDocumentSize, int maxMessageSize, List<String> compressors, @Nullable BsonArray saslSupportedMechanisms, @Nullable Integer logicalSessionTimeoutMinutes) {
        this(null, connectionId, maxWireVersion, serverType, maxBatchCount, maxDocumentSize, maxMessageSize, compressors, saslSupportedMechanisms, logicalSessionTimeoutMinutes);
    }

    public ConnectionDescription(@Nullable ObjectId serviceId, ConnectionId connectionId, int maxWireVersion, ServerType serverType, int maxBatchCount, int maxDocumentSize, int maxMessageSize, List<String> compressors, @Nullable BsonArray saslSupportedMechanisms) {
        this(serviceId, connectionId, maxWireVersion, serverType, maxBatchCount, maxDocumentSize, maxMessageSize, compressors, saslSupportedMechanisms, null);
    }

    private ConnectionDescription(@Nullable ObjectId serviceId, ConnectionId connectionId, int maxWireVersion, ServerType serverType, int maxBatchCount, int maxDocumentSize, int maxMessageSize, List<String> compressors, @Nullable BsonArray saslSupportedMechanisms, @Nullable Integer logicalSessionTimeoutMinutes) {
        this.serviceId = serviceId;
        this.connectionId = connectionId;
        this.serverType = serverType;
        this.maxBatchCount = maxBatchCount;
        this.maxDocumentSize = maxDocumentSize;
        this.maxMessageSize = maxMessageSize;
        this.maxWireVersion = maxWireVersion;
        this.compressors = Assertions.notNull("compressors", Collections.unmodifiableList(new ArrayList<String>(compressors)));
        this.saslSupportedMechanisms = saslSupportedMechanisms;
        this.logicalSessionTimeoutMinutes = logicalSessionTimeoutMinutes;
    }

    public ConnectionDescription withConnectionId(ConnectionId connectionId) {
        Assertions.notNull("connectionId", connectionId);
        return new ConnectionDescription(this.serviceId, connectionId, this.maxWireVersion, this.serverType, this.maxBatchCount, this.maxDocumentSize, this.maxMessageSize, this.compressors, this.saslSupportedMechanisms, this.logicalSessionTimeoutMinutes);
    }

    public ConnectionDescription withServiceId(ObjectId serviceId) {
        Assertions.notNull("serviceId", serviceId);
        return new ConnectionDescription(serviceId, this.connectionId, this.maxWireVersion, this.serverType, this.maxBatchCount, this.maxDocumentSize, this.maxMessageSize, this.compressors, this.saslSupportedMechanisms, this.logicalSessionTimeoutMinutes);
    }

    public ServerAddress getServerAddress() {
        return this.connectionId.getServerId().getAddress();
    }

    public ConnectionId getConnectionId() {
        return this.connectionId;
    }

    @Nullable
    public ObjectId getServiceId() {
        return this.serviceId;
    }

    public int getMaxWireVersion() {
        return this.maxWireVersion;
    }

    public ServerType getServerType() {
        return this.serverType;
    }

    public int getMaxBatchCount() {
        return this.maxBatchCount;
    }

    public int getMaxDocumentSize() {
        return this.maxDocumentSize;
    }

    public int getMaxMessageSize() {
        return this.maxMessageSize;
    }

    public List<String> getCompressors() {
        return this.compressors;
    }

    @Nullable
    public BsonArray getSaslSupportedMechanisms() {
        return this.saslSupportedMechanisms;
    }

    @Nullable
    public Integer getLogicalSessionTimeoutMinutes() {
        return this.logicalSessionTimeoutMinutes;
    }

    public static int getDefaultMaxMessageSize() {
        return 0x2000000;
    }

    public static int getDefaultMaxWriteBatchSize() {
        return 512;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ConnectionDescription that = (ConnectionDescription)o;
        if (this.maxWireVersion != that.maxWireVersion) {
            return false;
        }
        if (this.maxBatchCount != that.maxBatchCount) {
            return false;
        }
        if (this.maxDocumentSize != that.maxDocumentSize) {
            return false;
        }
        if (this.maxMessageSize != that.maxMessageSize) {
            return false;
        }
        if (!Objects.equals(this.serviceId, that.serviceId)) {
            return false;
        }
        if (!this.connectionId.equals(that.connectionId)) {
            return false;
        }
        if (this.serverType != that.serverType) {
            return false;
        }
        if (!this.compressors.equals(that.compressors)) {
            return false;
        }
        if (!Objects.equals(this.logicalSessionTimeoutMinutes, that.logicalSessionTimeoutMinutes)) {
            return false;
        }
        return Objects.equals(this.saslSupportedMechanisms, that.saslSupportedMechanisms);
    }

    public int hashCode() {
        int result = this.connectionId.hashCode();
        result = 31 * result + this.maxWireVersion;
        result = 31 * result + this.serverType.hashCode();
        result = 31 * result + this.maxBatchCount;
        result = 31 * result + this.maxDocumentSize;
        result = 31 * result + this.maxMessageSize;
        result = 31 * result + this.compressors.hashCode();
        result = 31 * result + (this.serviceId != null ? this.serviceId.hashCode() : 0);
        result = 31 * result + (this.saslSupportedMechanisms != null ? this.saslSupportedMechanisms.hashCode() : 0);
        result = 31 * result + (this.logicalSessionTimeoutMinutes != null ? this.logicalSessionTimeoutMinutes.hashCode() : 0);
        return result;
    }

    public String toString() {
        return "ConnectionDescription{connectionId=" + this.connectionId + ", maxWireVersion=" + this.maxWireVersion + ", serverType=" + (Object)((Object)this.serverType) + ", maxBatchCount=" + this.maxBatchCount + ", maxDocumentSize=" + this.maxDocumentSize + ", maxMessageSize=" + this.maxMessageSize + ", compressors=" + this.compressors + ", logicialSessionTimeoutMinutes=" + this.logicalSessionTimeoutMinutes + ", serviceId=" + this.serviceId + '}';
    }
}

