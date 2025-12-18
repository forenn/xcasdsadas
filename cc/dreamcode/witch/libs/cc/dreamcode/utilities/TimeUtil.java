/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import lombok.Generated;
import lombok.NonNull;

public final class TimeUtil {
    public static String format(long mills) {
        long seconds;
        long minutes;
        long hours;
        long days = TimeUnit.MILLISECONDS.toDays(mills);
        long millisecondsFinal = mills - days * 24L * 60L * 60L * 1000L - (hours = TimeUnit.MILLISECONDS.toHours(mills) - days * 24L) * 60L * 60L * 1000L - (minutes = TimeUnit.MILLISECONDS.toMinutes(mills) - days * 24L * 60L - hours * 60L) * 60L * 1000L - (seconds = TimeUnit.MILLISECONDS.toSeconds(mills) - days * 24L * 60L * 60L - hours * 60L * 60L - minutes * 60L) * 1000L;
        if (millisecondsFinal == 1000L) {
            --millisecondsFinal;
        }
        if (days != 0L) {
            if (millisecondsFinal == 0L) {
                return days + "d " + hours + "h " + minutes + "min " + seconds + "s";
            }
            return days + "d " + hours + "h " + minutes + "min " + seconds + "s " + millisecondsFinal + "ms";
        }
        if (hours != 0L) {
            if (millisecondsFinal == 0L) {
                return hours + "h " + minutes + "min " + seconds + "s";
            }
            return hours + "h " + minutes + "min " + seconds + "s " + millisecondsFinal + "ms";
        }
        if (minutes != 0L) {
            if (millisecondsFinal == 0L) {
                return minutes + "min " + seconds + "s";
            }
            return minutes + "min " + seconds + "s " + millisecondsFinal + "ms";
        }
        if (seconds != 0L) {
            if (millisecondsFinal == 0L) {
                return seconds + "s";
            }
            return seconds + "s " + millisecondsFinal + "ms";
        }
        return millisecondsFinal + "ms";
    }

    public static String format(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return TimeUtil.format(duration.toMillis());
    }

    public static String formatSec(long seconds) {
        long days = TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - days * 24L;
        long minutes = TimeUnit.SECONDS.toMinutes(seconds) - days * 24L * 60L - hours * 60L;
        long secs = seconds - days * 24L * 60L * 60L - hours * 60L * 60L - minutes * 60L;
        if (days != 0L) {
            return days + "d " + hours + "h " + minutes + "min " + secs + "s";
        }
        if (hours != 0L) {
            return hours + "h " + minutes + "min " + secs + "s";
        }
        if (minutes != 0L) {
            return minutes + "min " + secs + "s";
        }
        return secs + "s";
    }

    public static String formatSec(@NonNull Duration duration) {
        if (duration == null) {
            throw new NullPointerException("duration is marked non-null but is null");
        }
        return TimeUtil.formatSec(duration.getSeconds());
    }

    @Generated
    private TimeUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

