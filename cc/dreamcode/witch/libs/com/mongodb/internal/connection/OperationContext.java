/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import java.util.concurrent.atomic.AtomicLong;

public class OperationContext {
    private static final AtomicLong NEXT_ID = new AtomicLong(0L);
    private final long id = NEXT_ID.incrementAndGet();

    public long getId() {
        return this.id;
    }
}

