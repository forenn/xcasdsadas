/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.session;

import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public interface ServerSession {
    public BsonDocument getIdentifier();

    public long getTransactionNumber();

    public long advanceTransactionNumber();

    public boolean isClosed();

    public void markDirty();

    public boolean isMarkedDirty();
}

