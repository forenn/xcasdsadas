/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities;

import java.util.function.Consumer;
import lombok.Generated;
import lombok.NonNull;

public final class Validation {
    public static <T> void nonNull(T t, @NonNull Consumer<T> consumer) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        if (t == null) {
            return;
        }
        consumer.accept(t);
    }

    public static void isNull(Object ob, @NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (ob != null) {
            return;
        }
        runnable.run();
    }

    public static void isTrue(boolean b, @NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (!b) {
            return;
        }
        runnable.run();
    }

    public static void isFalse(boolean b, @NonNull Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (b) {
            return;
        }
        runnable.run();
    }

    @Generated
    private Validation() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

