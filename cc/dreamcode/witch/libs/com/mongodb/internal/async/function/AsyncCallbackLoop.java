/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.async.function;

import cc.dreamcode.witch.libs.com.mongodb.annotations.NotThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.AsyncCallbackRunnable;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.function.LoopState;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

@NotThreadSafe
public final class AsyncCallbackLoop
implements AsyncCallbackRunnable {
    private final LoopState state;
    private final AsyncCallbackRunnable body;

    public AsyncCallbackLoop(LoopState state, AsyncCallbackRunnable body) {
        this.state = state;
        this.body = body;
    }

    @Override
    public void run(SingleResultCallback<Void> callback) {
        this.body.run(new LoopingCallback(callback));
    }

    @NotThreadSafe
    private class LoopingCallback
    implements SingleResultCallback<Void> {
        private final SingleResultCallback<Void> wrapped;

        LoopingCallback(SingleResultCallback<Void> callback) {
            this.wrapped = callback;
        }

        @Override
        public void onResult(@Nullable Void result, @Nullable Throwable t) {
            if (t != null) {
                this.wrapped.onResult(null, t);
            } else {
                boolean continueLooping;
                try {
                    continueLooping = AsyncCallbackLoop.this.state.advance();
                } catch (Throwable e) {
                    this.wrapped.onResult(null, e);
                    return;
                }
                if (continueLooping) {
                    AsyncCallbackLoop.this.body.run(this);
                } else {
                    this.wrapped.onResult(result, null);
                }
            }
        }
    }
}

