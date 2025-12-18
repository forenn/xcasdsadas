/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;

@FunctionalInterface
public interface AsyncFunction<T, R> {
    public void unsafeFinish(T var1, SingleResultCallback<R> var2);
}

