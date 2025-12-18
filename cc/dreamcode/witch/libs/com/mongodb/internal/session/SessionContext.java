/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.session;

import cc.dreamcode.witch.libs.com.mongodb.ReadConcern;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;

public interface SessionContext {
    public boolean hasSession();

    public boolean isImplicitSession();

    public BsonDocument getSessionId();

    public boolean isCausallyConsistent();

    public long getTransactionNumber();

    public long advanceTransactionNumber();

    public boolean notifyMessageSent();

    @Nullable
    public BsonTimestamp getOperationTime();

    public void advanceOperationTime(@Nullable BsonTimestamp var1);

    @Nullable
    public BsonDocument getClusterTime();

    public void advanceClusterTime(@Nullable BsonDocument var1);

    public boolean isSnapshot();

    public void setSnapshotTimestamp(@Nullable BsonTimestamp var1);

    @Nullable
    public BsonTimestamp getSnapshotTimestamp();

    public boolean hasActiveTransaction();

    public ReadConcern getReadConcern();

    public void setRecoveryToken(BsonDocument var1);

    public void clearTransactionContext();

    public void markSessionDirty();

    public boolean isSessionMarkedDirty();
}

