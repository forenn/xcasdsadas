/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.thread;

import cc.dreamcode.witch.libs.com.mongodb.MongoInterruptedException;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.channels.ClosedByInterruptException;
import java.util.Optional;

public final class InterruptionUtil {
    public static MongoInterruptedException interruptAndCreateMongoInterruptedException(@Nullable String msg, @Nullable InterruptedException cause) {
        Thread.currentThread().interrupt();
        return new MongoInterruptedException(msg, cause);
    }

    public static Optional<MongoInterruptedException> translateInterruptedException(@Nullable Throwable e, @Nullable String message) {
        if (e instanceof InterruptedException) {
            return Optional.of(InterruptionUtil.interruptAndCreateMongoInterruptedException(message, (InterruptedException)e));
        }
        if (e instanceof InterruptedIOException && !(e instanceof SocketTimeoutException) || e instanceof ClosedByInterruptException || e instanceof SocketException && Thread.currentThread().isInterrupted()) {
            return Optional.of(new MongoInterruptedException(message, (Exception)e));
        }
        return Optional.empty();
    }

    private InterruptionUtil() {
    }
}

