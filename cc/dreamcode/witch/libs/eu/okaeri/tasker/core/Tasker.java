/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core;

import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.TaskerExecutor;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.SharedChain;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.chain.TaskerChain;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.delayer.Delayer;
import java.time.Duration;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.NonNull;

public class Tasker {
    protected final Map<String, Queue<Runnable>> sharedChains = new ConcurrentHashMap<String, Queue<Runnable>>();
    protected final Map<String, Queue<Runnable>> sharedChainsPriority = new ConcurrentHashMap<String, Queue<Runnable>>();
    protected final Map<String, Object> sharedChainsTasks = new ConcurrentHashMap<String, Object>();
    protected final Map<String, AtomicBoolean> sharedChainsLocks = new ConcurrentHashMap<String, AtomicBoolean>();
    protected final TaskerExecutor<?> executor;

    public static Tasker newPool(@NonNull TaskerExecutor<?> executor) {
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        return new Tasker(executor);
    }

    public Delayer newDelayer(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return Delayer.of(this.executor, duration);
    }

    public Delayer newDelayer(@NonNull Duration duration, @NonNull Duration checkRate) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        if (checkRate == null) {
            throw new NullPointerException("checkRate is marked non-null but is null");
        }
        return Delayer.of(this.executor, duration, checkRate);
    }

    public TaskerChain<Object> newChain() {
        return new TaskerChain<Object>(this.executor);
    }

    public TaskerChain<Object> newSharedChain(@NonNull String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.newSharedChain(name, false);
    }

    public TaskerChain<Object> newSharedChain(@NonNull String name, boolean priority) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (!this.sharedChainsTasks.containsKey(name)) {
            Object task = this.executor.schedule(() -> this.execSharedChainQueue(name), true);
            this.sharedChainsTasks.put(name, task);
        }
        return new SharedChain<Object>(this.executor, this.getSharedChainQueue(name, priority));
    }

    protected Queue<Runnable> getSharedChainQueue(@NonNull String name, boolean priority) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        Map<String, Queue<Runnable>> queueMap = priority ? this.sharedChainsPriority : this.sharedChains;
        return queueMap.computeIfAbsent(name, n -> new ConcurrentLinkedQueue());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void execSharedChainQueue(@NonNull String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        AtomicBoolean lock = this.sharedChainsLocks.computeIfAbsent(name, n -> new AtomicBoolean(false));
        if (lock.get()) {
            return;
        }
        lock.set(true);
        Queue<Runnable> queue = this.getSharedChainQueue(name, false);
        Queue<Runnable> priorityQueue = this.getSharedChainQueue(name, true);
        try {
            while (!priorityQueue.isEmpty()) {
                priorityQueue.poll().run();
            }
            int tasksDone = 0;
            while (!queue.isEmpty()) {
                if (tasksDone > 1 && !priorityQueue.isEmpty()) {
                    break;
                }
                queue.poll().run();
                ++tasksDone;
            }
        } finally {
            lock.set(false);
        }
    }

    protected Tasker(TaskerExecutor<?> executor) {
        this.executor = executor;
    }
}

