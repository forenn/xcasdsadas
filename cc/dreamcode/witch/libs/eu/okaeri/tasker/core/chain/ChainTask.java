/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain;

import java.time.Duration;
import java.util.function.Supplier;

class ChainTask {
    protected final Runnable runnable;
    protected final Duration delay;
    protected final Supplier<Boolean> async;
    protected final boolean exceptionHandler;

    public ChainTask(Runnable runnable, Duration delay, Supplier<Boolean> async, boolean exceptionHandler) {
        this.runnable = runnable;
        this.delay = delay;
        this.async = async;
        this.exceptionHandler = exceptionHandler;
    }

    public Runnable getRunnable() {
        return this.runnable;
    }

    public Duration getDelay() {
        return this.delay;
    }

    public Supplier<Boolean> getAsync() {
        return this.async;
    }

    public boolean isExceptionHandler() {
        return this.exceptionHandler;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ChainTask)) {
            return false;
        }
        ChainTask other = (ChainTask)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isExceptionHandler() != other.isExceptionHandler()) {
            return false;
        }
        Runnable this$runnable = this.getRunnable();
        Runnable other$runnable = other.getRunnable();
        if (this$runnable == null ? other$runnable != null : !this$runnable.equals(other$runnable)) {
            return false;
        }
        Duration this$delay = this.getDelay();
        Duration other$delay = other.getDelay();
        if (this$delay == null ? other$delay != null : !((Object)this$delay).equals(other$delay)) {
            return false;
        }
        Supplier<Boolean> this$async = this.getAsync();
        Supplier<Boolean> other$async = other.getAsync();
        return !(this$async == null ? other$async != null : !this$async.equals(other$async));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ChainTask;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isExceptionHandler() ? 79 : 97);
        Runnable $runnable = this.getRunnable();
        result = result * 59 + ($runnable == null ? 43 : $runnable.hashCode());
        Duration $delay = this.getDelay();
        result = result * 59 + ($delay == null ? 43 : ((Object)$delay).hashCode());
        Supplier<Boolean> $async = this.getAsync();
        result = result * 59 + ($async == null ? 43 : $async.hashCode());
        return result;
    }

    public String toString() {
        return "ChainTask(runnable=" + this.getRunnable() + ", delay=" + this.getDelay() + ", async=" + this.getAsync() + ", exceptionHandler=" + this.isExceptionHandler() + ")";
    }

    public void run() {
        this.getRunnable().run();
    }
}

