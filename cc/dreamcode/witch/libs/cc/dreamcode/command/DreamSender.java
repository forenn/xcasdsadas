/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import lombok.NonNull;

public interface DreamSender<T> {
    public Type getType();

    public String getName();

    public boolean hasPermission(@NonNull String var1);

    public T getHandler();

    public static enum Type {
        CONSOLE,
        CLIENT;

    }
}

