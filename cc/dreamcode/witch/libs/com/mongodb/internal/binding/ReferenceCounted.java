/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

public interface ReferenceCounted {
    public int getCount();

    public ReferenceCounted retain();

    public int release();
}

