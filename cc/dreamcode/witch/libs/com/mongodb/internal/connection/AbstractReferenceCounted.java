/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;
import java.util.concurrent.atomic.AtomicInteger;

abstract class AbstractReferenceCounted
implements ReferenceCounted {
    private final AtomicInteger referenceCount = new AtomicInteger(1);

    AbstractReferenceCounted() {
    }

    @Override
    public int getCount() {
        return this.referenceCount.get();
    }

    @Override
    public ReferenceCounted retain() {
        if (this.referenceCount.incrementAndGet() == 1) {
            throw new IllegalStateException("Attempted to increment the reference count when it is already 0");
        }
        return this;
    }

    @Override
    public int release() {
        int decrementedValue = this.referenceCount.decrementAndGet();
        if (decrementedValue < 0) {
            throw new IllegalStateException("Attempted to decrement the reference count below 0");
        }
        return decrementedValue;
    }
}

