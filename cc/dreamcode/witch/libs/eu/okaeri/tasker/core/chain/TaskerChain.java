/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerFuture;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.ChainTask;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.TaskerChainAccessor;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import lombok.NonNull;

public class TaskerChain<T> {
    protected static final Runnable NOOP_RUNNABLE = () -> {};
    protected final AtomicBoolean abort = new AtomicBoolean(false);
    protected final AtomicBoolean lastAsync = new AtomicBoolean(false);
    protected final AtomicBoolean executed = new AtomicBoolean(false);
    protected final AtomicBoolean done = new AtomicBoolean(false);
    protected final AtomicBoolean cancelled = new AtomicBoolean(false);
    protected final AtomicReference<Object> data = new AtomicReference();
    protected final AtomicReference<Exception> exception = new AtomicReference();
    protected final AtomicReference<Exception> trace = new AtomicReference();
    protected final AtomicReference<Object> currentTask = new AtomicReference();
    protected final AtomicInteger currentTaskIndex = new AtomicInteger(0);
    protected final List<ChainTask> tasks = new ArrayList<ChainTask>();
    protected final TaskerExecutor<Object> executor;
    private final TaskerChainAccessor accessor = new TaskerChainAccessor(this);

    public TaskerChain(@NonNull TaskerExecutor<?> executor) {
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        this.executor = executor;
    }

    @Deprecated
    public <N> TaskerChain<N> unsafe(@NonNull Consumer<TaskerChainAccessor> extension) {
        if (extension == null) {
            throw new NullPointerException("extension is marked non-null but is null");
        }
        extension.accept(this.accessor);
        return this;
    }

    @Deprecated
    public <D> D unsafeGet(@NonNull Function<TaskerChainAccessor, D> extension) {
        if (extension == null) {
            throw new NullPointerException("extension is marked non-null but is null");
        }
        return extension.apply(this.accessor);
    }

    public TaskerChain<T> sync(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        this.tasks.add(new ChainTask(runnable, Duration.ZERO, () -> false, false));
        return this;
    }

    public <N> TaskerChain<N> supplySync(@NonNull Supplier<N> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this.sync(() -> this.data.set(supplier.get()));
    }

    public TaskerChain<T> acceptSync(@NonNull Consumer<T> data) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        return this.sync(() -> data.accept(this.data.get()));
    }

    public <R> TaskerChain<R> transformSync(@NonNull Function<T, R> function) {
        if (function == null) {
            throw new NullPointerException("function is marked non-null but is null");
        }
        return this.supplySync(() -> function.apply(this.data.get()));
    }

    public TaskerChain<T> async(@NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        this.tasks.add(new ChainTask(runnable, Duration.ZERO, () -> true, false));
        return this;
    }

    public <N> TaskerChain<N> supplyAsync(@NonNull Supplier<N> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this.async(() -> this.data.set(supplier.get()));
    }

    public TaskerChain<T> acceptAsync(@NonNull Consumer<T> data) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        return this.async(() -> data.accept(this.data.get()));
    }

    public <R> TaskerChain<R> transformAsync(@NonNull Function<T, R> function) {
        if (function == null) {
            throw new NullPointerException("function is marked non-null but is null");
        }
        return this.supplyAsync(() -> function.apply(this.data.get()));
    }

    protected TaskerChain<T> _abortIf(@NonNull Predicate<T> predicate, @NonNull Supplier<Boolean> async) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (async == null) {
            throw new NullPointerException("async is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        Runnable runnable = () -> {
            if (predicate.test(this.data.get())) {
                this.abort.set(true);
            }
        };
        this.tasks.add(new ChainTask(runnable, Duration.ZERO, async, false));
        return this;
    }

    public TaskerChain<T> abortIf(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(predicate, this.lastAsync::get);
    }

    public TaskerChain<T> abortIfSync(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(predicate, () -> false);
    }

    public TaskerChain<T> abortIfAsync(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(predicate, () -> true);
    }

    public TaskerChain<T> abortIfNot(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(data -> !predicate.test(data), this.lastAsync::get);
    }

    public TaskerChain<T> abortIfSyncNot(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(data -> !predicate.test(data), () -> false);
    }

    public TaskerChain<T> abortIfAsyncNot(@NonNull Predicate<T> predicate) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        return this._abortIf(data -> !predicate.test(data), () -> true);
    }

    public TaskerChain<T> abortIfThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThenOrElse(predicate, whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfSyncThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse(predicate, whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfAsyncThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse(predicate, whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfNotThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThen((T data) -> !predicate.test(data), whenAbort);
    }

    public TaskerChain<T> abortIfSyncNotThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfSyncThen((T data) -> !predicate.test(data), whenAbort);
    }

    public TaskerChain<T> abortIfAsyncNotThen(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfAsyncThen((T data) -> !predicate.test(data), whenAbort);
    }

    public TaskerChain<T> abortIfOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse(predicate, NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfSyncOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse(predicate, NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfAsyncOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse(predicate, NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfNotOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfOrElse((T data) -> !predicate.test(data), whenContinue);
    }

    public TaskerChain<T> abortIfSyncNotOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncOrElse((T data) -> !predicate.test(data), whenContinue);
    }

    public TaskerChain<T> abortIfAsyncNotOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncOrElse((T data) -> !predicate.test(data), whenContinue);
    }

    private TaskerChain<T> _abortIfThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue, @NonNull Supplier<Boolean> async) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        if (async == null) {
            throw new NullPointerException("async is marked non-null but is null");
        }
        return this._abortIf(data -> {
            if (predicate.test(data)) {
                whenAbort.run();
                return true;
            }
            whenContinue.run();
            return false;
        }, async);
    }

    public TaskerChain<T> abortIfThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this._abortIfThenOrElse(predicate, whenAbort, whenContinue, this.lastAsync::get);
    }

    public TaskerChain<T> abortIfSyncThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this._abortIfThenOrElse(predicate, whenAbort, whenContinue, () -> false);
    }

    public TaskerChain<T> abortIfAsyncThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this._abortIfThenOrElse(predicate, whenAbort, whenContinue, () -> true);
    }

    public TaskerChain<T> abortIfNotThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse((T data) -> !predicate.test(data), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfSyncNotThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse((T data) -> !predicate.test(data), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfAsyncNotThenOrElse(@NonNull Predicate<T> predicate, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (predicate == null) {
            throw new NullPointerException("predicate is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse((T data) -> !predicate.test(data), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIf(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> supplier.getAsBoolean(), this.lastAsync::get);
    }

    public TaskerChain<T> abortIfSync(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> supplier.getAsBoolean(), () -> false);
    }

    public TaskerChain<T> abortIfAsync(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> supplier.getAsBoolean(), () -> true);
    }

    public TaskerChain<T> abortIfNot(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> !supplier.getAsBoolean(), this.lastAsync::get);
    }

    public TaskerChain<T> abortIfSyncNot(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> !supplier.getAsBoolean(), () -> false);
    }

    public TaskerChain<T> abortIfAsyncNot(@NonNull BooleanSupplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this._abortIf(unused -> !supplier.getAsBoolean(), () -> true);
    }

    public TaskerChain<T> abortIfThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfSyncThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfAsyncThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, NOOP_RUNNABLE);
    }

    public TaskerChain<T> abortIfNotThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThen((T unused) -> !supplier.getAsBoolean(), whenAbort);
    }

    public TaskerChain<T> abortIfSyncNotThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfSyncThen((T unused) -> !supplier.getAsBoolean(), whenAbort);
    }

    public TaskerChain<T> abortIfAsyncNotThen(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfAsyncThen((T unused) -> !supplier.getAsBoolean(), whenAbort);
    }

    public TaskerChain<T> abortIfOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse((T unused) -> supplier.getAsBoolean(), NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfSyncOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse((T unused) -> supplier.getAsBoolean(), NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfAsyncOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse((T unused) -> supplier.getAsBoolean(), NOOP_RUNNABLE, whenContinue);
    }

    public TaskerChain<T> abortIfNotOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfOrElse((T unused) -> !supplier.getAsBoolean(), whenContinue);
    }

    public TaskerChain<T> abortIfSyncNotOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncOrElse((T unused) -> !supplier.getAsBoolean(), whenContinue);
    }

    public TaskerChain<T> abortIfAsyncNotOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncOrElse((T unused) -> !supplier.getAsBoolean(), whenContinue);
    }

    public TaskerChain<T> abortIfThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfSyncThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfAsyncThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse((T unused) -> supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfNotThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse((T unused) -> !supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfSyncNotThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfSyncThenOrElse((T unused) -> !supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfAsyncNotThenOrElse(@NonNull BooleanSupplier supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfAsyncThenOrElse((T unused) -> !supplier.getAsBoolean(), whenAbort, whenContinue);
    }

    public TaskerChain<T> abortIfNull() {
        return this.abortIf(Objects::isNull);
    }

    public TaskerChain<T> delay(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        this.tasks.add(new ChainTask(NOOP_RUNNABLE, duration, this.lastAsync::get, false));
        return this;
    }

    protected <E extends Exception> TaskerChain<T> _handleException(@NonNull Function<E, T> handler, @NonNull Supplier<Boolean> async) {
        if (handler == null) {
            throw new NullPointerException("handler is marked non-null but is null");
        }
        if (async == null) {
            throw new NullPointerException("async is marked non-null but is null");
        }
        if (this.executed.get()) {
            throw new RuntimeException("Cannot modify already executed chain");
        }
        Runnable task = () -> {
            Exception exception = this.exception.get();
            if (exception == null) {
                return;
            }
            this.data.set(handler.apply(exception));
            this.exception.set(null);
        };
        this.tasks.add(new ChainTask(task, Duration.ZERO, async, true));
        return this;
    }

    public <E extends Exception> TaskerChain<T> handleExceptionSync(@NonNull Function<E, T> handler) {
        if (handler == null) {
            throw new NullPointerException("handler is marked non-null but is null");
        }
        return this._handleException(handler, () -> false);
    }

    public <E extends Exception> TaskerChain<T> handleExceptionAsync(@NonNull Function<E, T> handler) {
        if (handler == null) {
            throw new NullPointerException("handler is marked non-null but is null");
        }
        return this._handleException(handler, () -> true);
    }

    public <E extends Exception> TaskerChain<T> abortIfException(@NonNull Consumer<E> handler) {
        if (handler == null) {
            throw new NullPointerException("handler is marked non-null but is null");
        }
        return this._handleException(exception -> {
            handler.accept(exception);
            this.abort.set(true);
            return null;
        }, this.lastAsync::get);
    }

    public TaskerChain<T> abortIfException() {
        return this.abortIfException(Function.identity()::apply);
    }

    protected void _execute(Consumer<T> consumer, Consumer<Exception> unhandledExceptionConsumer) {
        if (this.executed.get()) {
            throw new RuntimeException("Cannot execute already executed chain");
        }
        this.trace.set(new RuntimeException("Chain trace point"));
        Runnable abortCallback = () -> {
            Exception unhandled = this.exception.get();
            if (unhandled != null) {
                if (unhandledExceptionConsumer != null) {
                    unhandledExceptionConsumer.accept(unhandled);
                } else {
                    Throwable throwable = this.trace.get().initCause(unhandled);
                    throw new RuntimeException("Unhandled chain exception", throwable);
                }
            }
            if (consumer != null) {
                consumer.accept(this.data.get());
            }
            this.done.set(true);
        };
        this._executeTask(0, abortCallback, unhandledExceptionConsumer);
    }

    protected void _executeTask(int index, Runnable abortCallback, Consumer<Exception> unhandledExceptionConsumer) {
        if (index >= this.tasks.size()) {
            abortCallback.run();
            return;
        }
        if (this.abort.get()) {
            abortCallback.run();
            return;
        }
        ChainTask task = this.tasks.get(index);
        Exception unhandled = this.exception.get();
        if (unhandled != null && !task.isExceptionHandler()) {
            if (unhandledExceptionConsumer != null) {
                unhandledExceptionConsumer.accept(unhandled);
                if (this.abort.get()) {
                    abortCallback.run();
                    return;
                }
            } else {
                Throwable throwable = this.trace.get().initCause(unhandled);
                throw new RuntimeException("Unhandled chain exception", throwable);
            }
        }
        boolean async = task.getAsync().get();
        Runnable callback = () -> {
            this.lastAsync.set(async);
            this._executeTask(index + 1, abortCallback, unhandledExceptionConsumer);
        };
        Runnable runnable = () -> {
            try {
                task.getRunnable().run();
            } catch (Exception exception) {
                this.exception.set(exception);
            }
            callback.run();
        };
        this.currentTaskIndex.set(index);
        this.currentTask.set(this.executor.runLater(runnable, task.getDelay(), async));
    }

    public void execute(@NonNull Consumer<T> consumer) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        this._execute(consumer, null);
    }

    public void execute() {
        this._execute(null, null);
    }

    public Future<T> executeFuture() {
        return new TaskerFuture(this);
    }

    public T await() {
        return this.await(-1L, null);
    }

    public T await(long timeout, TimeUnit unit) {
        if (this.executor.isMain()) {
            throw new IllegalStateException("cannot await synchronously");
        }
        Instant start = unit == null ? null : Instant.now();
        AtomicReference resource = new AtomicReference();
        AtomicReference exception = new AtomicReference();
        this._execute(resource::set, unhandledException -> {
            this.abort.set(true);
            this.cancelled.set(true);
            exception.set(unhandledException);
        });
        while (!this.isDone()) {
            Duration waitDuration;
            if (this.isCancelled()) {
                throw new TimeoutException("Task was cancelled");
            }
            if (unit != null && (waitDuration = Duration.between(start, Instant.now())).toNanos() >= unit.toNanos(timeout)) {
                this.cancel();
                throw new TimeoutException("No result after " + waitDuration);
            }
            Thread.sleep(1L);
        }
        Exception unhandledException2 = (Exception)exception.get();
        if (unhandledException2 != null) {
            throw unhandledException2;
        }
        return (T)resource.get();
    }

    public boolean cancel() {
        if (this.abort.get() || this.isCancelled()) {
            return false;
        }
        this.abort.set(true);
        this.cancelled.set(true);
        Object currentTask = this.currentTask.get();
        if (currentTask != null) {
            this.executor.cancel(currentTask);
        }
        return true;
    }

    public boolean isDone() {
        return this.done.get();
    }

    public boolean isCancelled() {
        return this.cancelled.get();
    }
}

