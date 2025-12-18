/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.TaskerChain;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class TaskerFuture<T>
implements Future<T> {
    protected final TaskerChain<T> chain;

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        return this.chain.cancel();
    }

    @Override
    public boolean isCancelled() {
        return this.chain.isCancelled();
    }

    @Override
    public boolean isDone() {
        return this.chain.isDone();
    }

    @Override
    public T get() {
        return this.chain.await();
    }

    @Override
    public T get(long timeout, TimeUnit unit) {
        return this.chain.await(timeout, unit);
    }

    public TaskerFuture(TaskerChain<T> chain) {
        this.chain = chain;
    }
}

