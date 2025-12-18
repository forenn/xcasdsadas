/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities;

import java.time.Duration;
import java.time.Instant;
import lombok.Generated;
import lombok.NonNull;

public final class MathUtil {
    public static double round(double number, int places) {
        double factor = Math.pow(10.0, places);
        return (double)Math.round(number * factor) / factor;
    }

    public static Duration difference(long startEpochMilli, long timeInMills) {
        return Duration.ofMillis(startEpochMilli + timeInMills - Instant.now().toEpochMilli());
    }

    public static Duration difference(long startEpochMilli, @NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return MathUtil.difference(startEpochMilli, duration.toMillis());
    }

    public static Duration difference(@NonNull Instant instant, long timeInMills) {
        if (instant == null) {
            throw new NullPointerException("instant is marked non-null but is null");
        }
        return Duration.ofMillis(instant.toEpochMilli() + timeInMills - Instant.now().toEpochMilli());
    }

    public static Duration difference(@NonNull Instant instant, @NonNull Duration duration) {
        if (instant == null) {
            throw new NullPointerException("instant is marked non-null but is null");
        }
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return MathUtil.difference(instant, duration.toMillis());
    }

    public static boolean isNegative(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return duration.isZero() || duration.isNegative();
    }

    @Generated
    private MathUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

