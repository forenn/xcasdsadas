/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.internal;

import cc.dreamcode.witch.libs.com.mongodb.ReadConcern;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.client.ClientSession;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.ReadOperation;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.WriteOperation;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public interface OperationExecutor {
    public <T> T execute(ReadOperation<T> var1, ReadPreference var2, ReadConcern var3);

    public <T> T execute(WriteOperation<T> var1, ReadConcern var2);

    public <T> T execute(ReadOperation<T> var1, ReadPreference var2, ReadConcern var3, @Nullable ClientSession var4);

    public <T> T execute(WriteOperation<T> var1, ReadConcern var2, @Nullable ClientSession var3);
}

