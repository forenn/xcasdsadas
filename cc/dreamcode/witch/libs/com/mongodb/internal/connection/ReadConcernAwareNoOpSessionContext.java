/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.ReadConcern;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.NoOpSessionContext;

public final class ReadConcernAwareNoOpSessionContext
extends NoOpSessionContext {
    private final ReadConcern readConcern;

    public ReadConcernAwareNoOpSessionContext(ReadConcern readConcern) {
        this.readConcern = Assertions.notNull("readConcern", readConcern);
    }

    @Override
    public ReadConcern getReadConcern() {
        return this.readConcern;
    }
}

