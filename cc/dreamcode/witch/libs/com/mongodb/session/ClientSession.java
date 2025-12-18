/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.session;

import cc.dreamcode.witch.libs.com.mongodb.ClientSessionOptions;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.com.mongodb.session.ServerSession;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import java.io.Closeable;

@NotThreadSafe
public interface ClientSession
extends Closeable {
    @Nullable
    public ServerAddress getPinnedServerAddress();

    @Nullable
    public Object getTransactionContext();

    public void setTransactionContext(ServerAddress var1, Object var2);

    public void clearTransactionContext();

    @Nullable
    public BsonDocument getRecoveryToken();

    public void setRecoveryToken(BsonDocument var1);

    public ClientSessionOptions getOptions();

    public boolean isCausallyConsistent();

    public Object getOriginator();

    public ServerSession getServerSession();

    public BsonTimestamp getOperationTime();

    public void advanceOperationTime(@Nullable BsonTimestamp var1);

    public void advanceClusterTime(@Nullable BsonDocument var1);

    public void setSnapshotTimestamp(@Nullable BsonTimestamp var1);

    @Nullable
    public BsonTimestamp getSnapshotTimestamp();

    public BsonDocument getClusterTime();

    @Override
    public void close();
}

