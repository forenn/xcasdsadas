/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async.function;

import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.AsyncCallbackSupplier;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.RetryState;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;

@NotThreadSafe
public final class RetryingAsyncCallbackSupplier<R>
implements AsyncCallbackSupplier<R> {
    private final RetryState state;
    private final BiPredicate<RetryState, Throwable> retryPredicate;
    private final BinaryOperator<Throwable> failedResultTransformer;
    private final AsyncCallbackSupplier<R> asyncFunction;

    public RetryingAsyncCallbackSupplier(RetryState state, BinaryOperator<Throwable> failedResultTransformer, BiPredicate<RetryState, Throwable> retryPredicate, AsyncCallbackSupplier<R> asyncFunction) {
        this.state = state;
        this.retryPredicate = retryPredicate;
        this.failedResultTransformer = failedResultTransformer;
        this.asyncFunction = asyncFunction;
    }

    public RetryingAsyncCallbackSupplier(RetryState state, BiPredicate<RetryState, Throwable> retryPredicate, AsyncCallbackSupplier<R> asyncFunction) {
        this(state, (previouslyChosenFailure, lastAttemptFailure) -> lastAttemptFailure, retryPredicate, asyncFunction);
    }

    @Override
    public void get(SingleResultCallback<R> callback) {
        this.asyncFunction.get(new RetryingCallback(callback));
    }

    @NotThreadSafe
    private class RetryingCallback
    implements SingleResultCallback<R> {
        private final SingleResultCallback<R> wrapped;

        RetryingCallback(SingleResultCallback<R> callback) {
            this.wrapped = callback;
        }

        @Override
        public void onResult(@Nullable R result, @Nullable Throwable t) {
            if (t != null) {
                try {
                    RetryingAsyncCallbackSupplier.this.state.advanceOrThrow(t, (BinaryOperator<Throwable>)RetryingAsyncCallbackSupplier.this.failedResultTransformer, (BiPredicate<RetryState, Throwable>)RetryingAsyncCallbackSupplier.this.retryPredicate);
                } catch (Throwable failedResult) {
                    this.wrapped.onResult(null, failedResult);
                    return;
                }
                RetryingAsyncCallbackSupplier.this.asyncFunction.get(this);
            } else {
                this.wrapped.onResult(result, null);
            }
        }
    }
}

