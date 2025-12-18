/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.tasker.core;

import java.time.Duration;
import lombok.NonNull;

public interface TaskerExecutor<T> {
    default public boolean hasMain() {
        return true;
    }

    public boolean isMain();

    public T schedule(@NonNull Runnable var1, boolean var2);

    public T schedule(@NonNull Runnable var1, @NonNull Duration var2, @NonNull Duration var3, boolean var4);

    default public T schedule(@NonNull Runnable runnable, @NonNull Duration rate, boolean async) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (rate == null) {
            throw new NullPointerException("rate is marked non-null but is null");
        }
        return this.schedule(runnable, rate, rate, async);
    }

    public T run(@NonNull Runnable var1, boolean var2);

    public T runLater(@NonNull Runnable var1, @NonNull Duration var2, boolean var3);

    public void cancel(@NonNull T var1);
}

