/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice;

import java.util.Collection;
import java.util.Map;
import lombok.NonNull;

public interface NoticeSender<T> {
    public void send(@NonNull T var1);

    public void send(@NonNull T var1, @NonNull Map<String, Object> var2);

    public void send(@NonNull T var1, @NonNull Map<String, Object> var2, boolean var3);

    public void send(@NonNull Collection<T> var1);

    public void send(@NonNull Collection<T> var1, @NonNull Map<String, Object> var2);

    public void send(@NonNull Collection<T> var1, @NonNull Map<String, Object> var2, boolean var3);
}

