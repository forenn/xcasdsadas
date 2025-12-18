/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.time;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import java.time.Duration;

@Immutable
public final class TimePoint
implements Comparable<TimePoint> {
    private final long nanos;

    private TimePoint(long nanos) {
        this.nanos = nanos;
    }

    public static TimePoint now() {
        return TimePoint.at(System.nanoTime());
    }

    static TimePoint at(long nanos) {
        return new TimePoint(nanos);
    }

    public Duration durationSince(TimePoint t) {
        return Duration.ofNanos(this.nanos - t.nanos);
    }

    public Duration elapsed() {
        return Duration.ofNanos(System.nanoTime() - this.nanos);
    }

    public TimePoint add(Duration duration) {
        long durationNanos = duration.toNanos();
        return TimePoint.at(this.nanos + durationNanos);
    }

    @Override
    public int compareTo(TimePoint t) {
        return Long.signum(this.nanos - t.nanos);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        TimePoint timePoint = (TimePoint)o;
        return this.nanos == timePoint.nanos;
    }

    public int hashCode() {
        return Long.hashCode(this.nanos);
    }

    public String toString() {
        return "TimePoint{nanos=" + this.nanos + '}';
    }
}

