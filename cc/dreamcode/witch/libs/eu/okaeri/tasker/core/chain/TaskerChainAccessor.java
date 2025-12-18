/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.ChainTask;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.TaskerChain;
import java.time.Duration;
import java.util.function.Supplier;
import lombok.NonNull;

public class TaskerChainAccessor {
    private final TaskerChain<?> chain;

    public void abort(boolean abort) {
        this.chain.abort.set(abort);
    }

    public boolean abort() {
        return this.chain.abort.get();
    }

    public void data(Object newValue) {
        this.chain.data.set(newValue);
    }

    public <D> D data() {
        return (D)this.chain.data.get();
    }

    public <D> D dataOr(D other) {
        D data = this.data();
        return data == null ? other : data;
    }

    public boolean lastAsync() {
        return this.chain.lastAsync.get();
    }

    public void taskInsert(@NonNull Runnable runnable, @NonNull Supplier<Boolean> async) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (async == null) {
            throw new NullPointerException("async is marked non-null but is null");
        }
        this.chain.tasks.add(this.chain.currentTaskIndex.get() + 1, new ChainTask(runnable, Duration.ZERO, async, false));
    }

    public void task(@NonNull Runnable runnable, @NonNull Supplier<Boolean> async) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (async == null) {
            throw new NullPointerException("async is marked non-null but is null");
        }
        if (this.chain.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        this.chain.tasks.add(new ChainTask(runnable, Duration.ZERO, async, false));
    }

    public void taskInsert(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.taskInsert(runnable, this::lastAsync);
    }

    public void task(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.task(runnable, this::lastAsync);
    }

    public void syncInsert(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.taskInsert(runnable, () -> false);
    }

    public void sync(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.task(runnable, () -> false);
    }

    public void asyncInsert(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.taskInsert(runnable, () -> true);
    }

    public void async(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        this.task(runnable, () -> true);
    }

    public void delayInsert(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        this.chain.tasks.add(this.chain.currentTaskIndex.get() + 1, new ChainTask(TaskerChain.NOOP_RUNNABLE, duration, this::lastAsync, false));
    }

    public void delay(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        if (this.chain.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        this.chain.tasks.add(new ChainTask(TaskerChain.NOOP_RUNNABLE, duration, this::lastAsync, false));
    }

    protected TaskerChainAccessor(TaskerChain<?> chain) {
        this.chain = chain;
    }
}

