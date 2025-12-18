/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async.function;

import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.RetryState;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

@NotThreadSafe
public final class RetryingSyncSupplier<R>
implements Supplier<R> {
    private final RetryState state;
    private final BiPredicate<RetryState, Throwable> retryPredicate;
    private final BinaryOperator<Throwable> failedResultTransformer;
    private final Supplier<R> syncFunction;

    public RetryingSyncSupplier(RetryState state, BinaryOperator<Throwable> failedResultTransformer, BiPredicate<RetryState, Throwable> retryPredicate, Supplier<R> syncFunction) {
        this.state = state;
        this.retryPredicate = retryPredicate;
        this.failedResultTransformer = failedResultTransformer;
        this.syncFunction = syncFunction;
    }

    @Override
    public R get() {
        while (true) {
            try {
                return this.syncFunction.get();
            } catch (RuntimeException attemptException) {
                this.state.advanceOrThrow(attemptException, this.failedResultTransformer, this.retryPredicate);
                continue;
            } catch (Exception attemptException) {
                this.state.advanceOrThrow(new RuntimeException(attemptException), this.failedResultTransformer, this.retryPredicate);
                continue;
            }
            break;
        }
    }
}

