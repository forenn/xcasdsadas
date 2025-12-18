/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public final class MongoConnectionPoolClearedException
extends MongoClientException {
    private static final long serialVersionUID = 1L;

    public MongoConnectionPoolClearedException(ServerId connectionPoolServerId, @Nullable Throwable cause) {
        super("Connection pool for " + Assertions.assertNotNull(connectionPoolServerId) + " is paused" + (cause == null ? "" : " because another operation failed"), cause);
    }
}

