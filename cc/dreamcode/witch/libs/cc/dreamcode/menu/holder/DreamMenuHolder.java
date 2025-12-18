/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.holder;

import lombok.NonNull;

public interface DreamMenuHolder<P> {
    public void open(@NonNull P var1);

    public void dispose();
}

