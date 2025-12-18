/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BufferProvider;
import cc.dreamcode.witch.libs.com.mongodb.internal.thread.DaemonThreadFactory;
import cc.dreamcode.witch.libs.org.bson.ByteBuf;
import cc.dreamcode.witch.libs.org.bson.ByteBufNIO;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PowerOfTwoBufferPool
implements BufferProvider {
    public static final PowerOfTwoBufferPool DEFAULT = new PowerOfTwoBufferPool().enablePruning();
    private final Map<Integer, BufferPool> powerOfTwoToPoolMap = new HashMap<Integer, BufferPool>();
    private final long maxIdleTimeNanos;
    private final ScheduledExecutorService pruner;

    PowerOfTwoBufferPool() {
        this(24);
    }

    PowerOfTwoBufferPool(int highestPowerOfTwo) {
        this(highestPowerOfTwo, 1L, TimeUnit.MINUTES);
    }

    PowerOfTwoBufferPool(int highestPowerOfTwo, long maxIdleTime, TimeUnit timeUnit) {
        int powerOfTwo = 1;
        for (int i = 0; i <= highestPowerOfTwo; ++i) {
            int size = powerOfTwo;
            this.powerOfTwoToPoolMap.put(i, new BufferPool(size));
            powerOfTwo <<= 1;
        }
        this.maxIdleTimeNanos = timeUnit.toNanos(maxIdleTime);
        this.pruner = Executors.newSingleThreadScheduledExecutor(new DaemonThreadFactory("BufferPoolPruner"));
    }

    PowerOfTwoBufferPool enablePruning() {
        this.pruner.scheduleAtFixedRate(this::prune, this.maxIdleTimeNanos, this.maxIdleTimeNanos / 2L, TimeUnit.NANOSECONDS);
        return this;
    }

    void disablePruning() {
        this.pruner.shutdownNow();
    }

    @Override
    public ByteBuf getBuffer(int size) {
        return new PooledByteBufNIO(this.getByteBuffer(size));
    }

    public ByteBuffer getByteBuffer(int size) {
        BufferPool pool = this.powerOfTwoToPoolMap.get(PowerOfTwoBufferPool.log2(PowerOfTwoBufferPool.roundUpToNextHighestPowerOfTwo(size)));
        ByteBuffer byteBuffer = pool == null ? this.createNew(size) : pool.get().getBuffer();
        byteBuffer.clear();
        byteBuffer.limit(size);
        return byteBuffer;
    }

    private ByteBuffer createNew(int size) {
        ByteBuffer buf = ByteBuffer.allocate(size);
        buf.order(ByteOrder.LITTLE_ENDIAN);
        return buf;
    }

    public void release(ByteBuffer buffer) {
        BufferPool pool = this.powerOfTwoToPoolMap.get(PowerOfTwoBufferPool.log2(PowerOfTwoBufferPool.roundUpToNextHighestPowerOfTwo(buffer.capacity())));
        if (pool != null) {
            pool.release(new IdleTrackingByteBuffer(buffer));
        }
    }

    private void prune() {
        this.powerOfTwoToPoolMap.values().forEach(BufferPool::prune);
    }

    static int log2(int powerOfTwo) {
        return 31 - Integer.numberOfLeadingZeros(powerOfTwo);
    }

    static int roundUpToNextHighestPowerOfTwo(int size) {
        int v = size;
        --v;
        v |= v >> 1;
        v |= v >> 2;
        v |= v >> 4;
        v |= v >> 8;
        v |= v >> 16;
        return ++v;
    }

    private final class BufferPool {
        private final int bufferSize;
        private final ConcurrentLinkedDeque<IdleTrackingByteBuffer> available = new ConcurrentLinkedDeque();

        BufferPool(int bufferSize) {
            this.bufferSize = bufferSize;
        }

        IdleTrackingByteBuffer get() {
            IdleTrackingByteBuffer buffer = this.available.pollLast();
            if (buffer != null) {
                return buffer;
            }
            return new IdleTrackingByteBuffer(PowerOfTwoBufferPool.this.createNew(this.bufferSize));
        }

        void release(IdleTrackingByteBuffer t) {
            this.available.addLast(t);
        }

        void prune() {
            long now = System.nanoTime();
            this.available.removeIf(cur -> now - cur.getLastUsedNanos() >= PowerOfTwoBufferPool.this.maxIdleTimeNanos);
        }
    }

    private class PooledByteBufNIO
    extends ByteBufNIO {
        PooledByteBufNIO(ByteBuffer buf) {
            super(buf);
        }

        @Override
        public void release() {
            ByteBuffer wrapped = this.asNIO();
            super.release();
            if (this.getReferenceCount() == 0) {
                PowerOfTwoBufferPool.this.release(wrapped);
            }
        }
    }

    private static final class IdleTrackingByteBuffer {
        private final long lastUsedNanos = System.nanoTime();
        private final ByteBuffer buffer;

        private IdleTrackingByteBuffer(ByteBuffer buffer) {
            this.buffer = buffer;
        }

        public long getLastUsedNanos() {
            return this.lastUsedNanos;
        }

        public ByteBuffer getBuffer() {
            return this.buffer;
        }
    }
}

