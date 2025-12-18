/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.assertions;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.Collection;
import java.util.function.Supplier;

public final class Assertions {
    public static <T> T notNull(String name, T value) {
        if (value == null) {
            throw new IllegalArgumentException(name + " can not be null");
        }
        return value;
    }

    public static <T> Iterable<T> notNullElements(String name, Iterable<T> values) {
        if (values == null) {
            throw new IllegalArgumentException(name + " can not be null");
        }
        for (T value : values) {
            if (value != null) continue;
            throw new IllegalArgumentException(name + " can not contain null");
        }
        return values;
    }

    public static void isTrue(String name, boolean condition) {
        if (!condition) {
            throw new IllegalStateException("state should be: " + name);
        }
    }

    public static void isTrueArgument(String name, boolean condition) {
        if (!condition) {
            throw new IllegalArgumentException("state should be: " + name);
        }
    }

    public static void doesNotContainNull(String name, Collection<?> collection) {
        for (Object o : collection) {
            if (o != null) continue;
            throw new IllegalArgumentException(name + " can not contain a null value");
        }
    }

    @Nullable
    public static <T> T assertNull(@Nullable T value) throws AssertionError {
        if (value != null) {
            throw new AssertionError((Object)value.toString());
        }
        return null;
    }

    public static <T> T assertNotNull(@Nullable T value) throws AssertionError {
        if (value == null) {
            throw new AssertionError();
        }
        return value;
    }

    public static boolean assertTrue(boolean value) throws AssertionError {
        if (!value) {
            throw new AssertionError();
        }
        return true;
    }

    public static boolean assertFalse(boolean value) throws AssertionError {
        if (value) {
            throw new AssertionError();
        }
        return false;
    }

    public static AssertionError fail() throws AssertionError {
        throw new AssertionError();
    }

    public static AssertionError fail(String msg) throws AssertionError {
        throw new AssertionError((Object)Assertions.assertNotNull(msg));
    }

    public static <T> T doesNotThrow(Supplier<T> supplier) throws AssertionError {
        try {
            return supplier.get();
        } catch (Exception e) {
            throw new AssertionError(e.getMessage(), e);
        }
    }

    private Assertions() {
    }
}

