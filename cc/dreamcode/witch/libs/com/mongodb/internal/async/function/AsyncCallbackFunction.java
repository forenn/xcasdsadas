/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async.function;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;

@FunctionalInterface
public interface AsyncCallbackFunction<P, R> {
    public void apply(P var1, SingleResultCallback<R> var2);
}

