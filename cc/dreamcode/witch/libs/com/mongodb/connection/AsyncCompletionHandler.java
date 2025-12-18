/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public interface AsyncCompletionHandler<T> {
    public void completed(@Nullable T var1);

    public void failed(Throwable var1);

    default public SingleResultCallback<T> asCallback() {
        return (r, t) -> {
            if (t != null) {
                this.failed(t);
            } else {
                this.completed(r);
            }
        };
    }
}

