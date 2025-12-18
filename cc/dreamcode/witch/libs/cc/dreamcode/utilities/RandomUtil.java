/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities;

import java.util.Random;
import lombok.Generated;

public final class RandomUtil {
    public static int nextInteger(int min, int max) {
        if (max < min) {
            throw new IllegalArgumentException("Max value cannot be smaller than min.");
        }
        return new Random().ints(min, max).findAny().orElse(min);
    }

    public static int nextInteger(int max) {
        return RandomUtil.nextInteger(0, max);
    }

    public static long nextLong(long min, long max) {
        if (max < min) {
            throw new IllegalArgumentException("Max value cannot be smaller than min.");
        }
        return new Random().longs(min, max).findAny().orElse(min);
    }

    public static long nextLong(long max) {
        if (max < 0L) {
            throw new IllegalArgumentException("Max value cannot be smaller than 0.");
        }
        return RandomUtil.nextLong(0L, max);
    }

    public static double nextDouble(double min, double max) {
        if (max < min) {
            throw new IllegalArgumentException("Max value cannot be smaller than min.");
        }
        return new Random().doubles(min, max).findAny().orElse(min);
    }

    public static double nextDouble(double max) {
        if (max < 0.0) {
            throw new IllegalArgumentException("Max value cannot be smaller than 0.");
        }
        return RandomUtil.nextDouble(0.0, max);
    }

    public static boolean nextBoolean() {
        return RandomUtil.nextInteger(1) >= 1;
    }

    public static boolean chance(double percent) {
        return percent >= 100.0 || percent >= RandomUtil.nextDouble(0.0, 100.0);
    }

    public static String alphabetic(int length) {
        Random random = new Random();
        int leftLimit = 97;
        int rightLimit = 122;
        return random.ints(97, 123).limit(length).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
    }

    public static String alphanumeric(int length) {
        Random random = new Random();
        int leftLimit = 48;
        int rightLimit = 122;
        return random.ints(48, 123).filter(i -> !(i > 57 && i < 65 || i > 90 && i < 97)).limit(length).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
    }

    @Generated
    private RandomUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

