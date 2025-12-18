/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core.delayer;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import lombok.NonNull;

public class Delayer {
    private static final Runnable NOOP_RUNNABLE = () -> {};
    protected final AtomicReference<Object> task = new AtomicReference<Object>(null);
    protected final AtomicReference<Instant> started = new AtomicReference<Object>(null);
    protected final AtomicBoolean abort = new AtomicBoolean(false);
    protected final List<Supplier<Boolean>> abortWhen = new ArrayList<Supplier<Boolean>>();
    protected final List<Supplier<Boolean>> forceWhen = new ArrayList<Supplier<Boolean>>();
    protected final List<Runnable> actions = new ArrayList<Runnable>();
    protected final List<Runnable> forcedActions = new ArrayList<Runnable>();
    protected final TaskerExecutor<Object> executor;
    protected final Duration duration;
    protected final Duration checkRate;

    public static Delayer of(@NonNull TaskerExecutor<?> executor, @NonNull Duration duration) {
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return Delayer.of(executor, duration, duration.dividedBy(10L));
    }

    public static Delayer of(@NonNull TaskerExecutor<?> executor, @NonNull Duration duration, @NonNull Duration checkRate) {
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        if (checkRate == null) {
            throw new NullPointerException("checkRate is marked non-null but is null");
        }
        return new Delayer(executor, duration, checkRate);
    }

    public Delayer abortIf(@NonNull Supplier<Boolean> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        this.abortWhen.add(supplier);
        return this;
    }

    public Delayer abortIfNot(@NonNull Supplier<Boolean> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this.abortIf(() -> (Boolean)supplier.get() == false);
    }

    public Delayer abortIfThen(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThenOrElse(supplier, whenAbort, NOOP_RUNNABLE);
    }

    public Delayer abortIfNotThen(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenAbort) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        return this.abortIfThen(() -> (Boolean)supplier.get() == false, whenAbort);
    }

    public Delayer abortIfOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse(supplier, NOOP_RUNNABLE, whenContinue);
    }

    public Delayer abortIfNotOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfOrElse(() -> (Boolean)supplier.get() == false, whenContinue);
    }

    public Delayer abortIfThenOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIf(() -> {
            if (((Boolean)supplier.get()).booleanValue()) {
                whenAbort.run();
                return true;
            }
            whenContinue.run();
            return false;
        });
    }

    public Delayer abortIfNotThenOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenAbort, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenAbort == null) {
            throw new NullPointerException("whenAbort is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.abortIfThenOrElse(() -> (Boolean)supplier.get() == false, whenAbort, whenContinue);
    }

    public Delayer forceIf(@NonNull Supplier<Boolean> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        this.forceWhen.add(supplier);
        return this;
    }

    public Delayer forceIfNot(@NonNull Supplier<Boolean> supplier) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        return this.forceIf(() -> (Boolean)supplier.get() == false);
    }

    public Delayer forceIfThen(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenForce) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenForce == null) {
            throw new NullPointerException("whenForce is marked non-null but is null");
        }
        return this.forceIfThenOrElse(supplier, whenForce, NOOP_RUNNABLE);
    }

    public Delayer forceIfNotThen(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenForce) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenForce == null) {
            throw new NullPointerException("whenForce is marked non-null but is null");
        }
        return this.forceIfThen(() -> (Boolean)supplier.get() == false, whenForce);
    }

    public Delayer forceIfOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.forceIfThenOrElse(supplier, NOOP_RUNNABLE, whenContinue);
    }

    public Delayer forceIfNotOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.forceIfOrElse(() -> (Boolean)supplier.get() == false, whenContinue);
    }

    public Delayer forceIfThenOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenForce, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenForce == null) {
            throw new NullPointerException("whenForce is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.forceIf(() -> {
            if (((Boolean)supplier.get()).booleanValue()) {
                whenForce.run();
                return true;
            }
            whenContinue.run();
            return false;
        });
    }

    public Delayer forceIfNotThenOrElse(@NonNull Supplier<Boolean> supplier, @NonNull Runnable whenForce, @NonNull Runnable whenContinue) {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (whenForce == null) {
            throw new NullPointerException("whenForce is marked non-null but is null");
        }
        if (whenContinue == null) {
            throw new NullPointerException("whenContinue is marked non-null but is null");
        }
        return this.forceIfThenOrElse(() -> (Boolean)supplier.get() == false, whenForce, whenContinue);
    }

    public Delayer delayed(@NonNull Runnable action) {
        if (action == null) {
            throw new NullPointerException("action is marked non-null but is null");
        }
        this.actions.add(action);
        return this;
    }

    public Delayer forced(@NonNull Runnable action) {
        if (action == null) {
            throw new NullPointerException("action is marked non-null but is null");
        }
        this.forcedActions.add(action);
        return this;
    }

    public Delayer executeSync() {
        return this.execute(false);
    }

    public Delayer executeAsync() {
        return this.execute(true);
    }

    public Delayer execute(boolean async) {
        if (this.started.get() != null) {
            throw new RuntimeException("Cannot execute already executed chain");
        }
        this.started.set(Instant.now());
        this.task.set(this.executor.schedule(this::run, this.checkRate, async));
        return this;
    }

    protected void run() {
        if (this.abort.get()) {
            return;
        }
        for (Supplier<Boolean> abortWhenSupplier : this.abortWhen) {
            try {
                if (!abortWhenSupplier.get().booleanValue()) {
                    continue;
                }
            } catch (Throwable throwable) {
                this.cancel();
                throw throwable;
            }
            this.cancel();
            return;
        }
        for (Supplier<Boolean> forceWhenSupplier : this.forceWhen) {
            try {
                if (!forceWhenSupplier.get().booleanValue()) {
                    continue;
                }
            } catch (Throwable throwable) {
                this.cancel();
                throw throwable;
            }
            this.cancel();
            this.forcedActions.forEach(Runnable::run);
            this.actions.forEach(Runnable::run);
            return;
        }
        if (Duration.between(this.started.get(), Instant.now()).compareTo(this.duration) < 0) {
            return;
        }
        this.cancel();
        this.actions.forEach(Runnable::run);
    }

    public boolean cancel() {
        if (this.abort.get()) {
            return false;
        }
        this.abort.set(true);
        this.executor.cancel(this.task.get());
        return true;
    }

    protected Delayer(TaskerExecutor<Object> executor, Duration duration, Duration checkRate) {
        this.executor = executor;
        this.duration = duration;
        this.checkRate = checkRate;
    }
}

