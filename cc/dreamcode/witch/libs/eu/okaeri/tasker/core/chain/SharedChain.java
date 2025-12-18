/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.TaskerChain;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import lombok.NonNull;

public class SharedChain<T>
extends TaskerChain<T> {
    protected final Queue<Runnable> queue;
    protected final AtomicBoolean executed = new AtomicBoolean(false);

    public SharedChain(@NonNull TaskerExecutor<?> executor, @NonNull Queue<Runnable> queue) {
        super(executor);
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        if (queue == null) {
            throw new NullPointerException("queue is marked non-null but is null");
        }
        this.queue = queue;
    }

    @Override
    public void execute() {
        if (this.executed.get()) {
            throw new RuntimeException("Cannot execute already executed chain");
        }
        this.executed.set(true);
        this.queue.add(() -> super.await());
    }

    @Override
    public void execute(@NonNull Consumer<T> consumer) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot execute already executed chain");
        }
        this.executed.set(true);
        this.queue.add(() -> consumer.accept(super.await()));
    }
}

