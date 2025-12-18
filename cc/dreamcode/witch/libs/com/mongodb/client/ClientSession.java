/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.TransactionOptions;
import cc.dreamcode.witch.libs.com.mongodb.client.TransactionBody;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public interface ClientSession
extends cc.dreamcode.witch.libs.com.mongodb.session.ClientSession {
    @Override
    @Nullable
    public ServerAddress getPinnedServerAddress();

    public boolean hasActiveTransaction();

    public boolean notifyMessageSent();

    public void notifyOperationInitiated(Object var1);

    public TransactionOptions getTransactionOptions();

    public void startTransaction();

    public void startTransaction(TransactionOptions var1);

    public void commitTransaction();

    public void abortTransaction();

    public <T> T withTransaction(TransactionBody<T> var1);

    public <T> T withTransaction(TransactionBody<T> var1, TransactionOptions var2);
}

