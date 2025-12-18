/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.math.BigInteger;
import java.time.Duration;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.NonNull;

public class DurationTransformer
implements ObjectTransformer<Duration> {
    private static final Pattern SIMPLE_DURATION_PATTERN = Pattern.compile("(?<value>-?[0-9]+)(?<unit>ms|ns|d|h|m|s)");
    private static final Pattern JBOD_FULL_DURATION_PATTERN = Pattern.compile("((-?[0-9]+)(ms|ns|d|h|m|s))+");

    @Override
    public Class<?> getGeneric() {
        return Duration.class;
    }

    @Override
    public Optional<Duration> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return DurationTransformer.readJbodPattern(input);
    }

    private static Duration timeToDuration(long longValue, String unit) {
        switch (unit) {
            case "d": {
                return Duration.ofDays(longValue);
            }
            case "h": {
                return Duration.ofHours(longValue);
            }
            case "m": {
                return Duration.ofMinutes(longValue);
            }
            case "s": {
                return Duration.ofSeconds(longValue);
            }
            case "ms": {
                return Duration.ofMillis(longValue);
            }
            case "ns": {
                return Duration.ofNanos(longValue);
            }
        }
        throw new IllegalArgumentException("Really, this one should not be possible: " + unit);
    }

    private static Optional<Duration> readJbodPattern(String text) {
        text = text.toLowerCase(Locale.ROOT);
        Matcher fullMatcher = JBOD_FULL_DURATION_PATTERN.matcher(text = text.replace(" ", ""));
        if (!fullMatcher.matches()) {
            return Optional.empty();
        }
        Matcher matcher = SIMPLE_DURATION_PATTERN.matcher(text);
        boolean matched = false;
        BigInteger currentValue = BigInteger.valueOf(0L);
        while (matcher.find()) {
            matched = true;
            long longValue = Long.parseLong(matcher.group("value"));
            String unit = matcher.group("unit");
            currentValue = currentValue.add(BigInteger.valueOf(DurationTransformer.timeToDuration(longValue, unit).toNanos()));
        }
        return matched ? Optional.of(Duration.ofNanos(currentValue.longValueExact())) : Optional.empty();
    }
}

