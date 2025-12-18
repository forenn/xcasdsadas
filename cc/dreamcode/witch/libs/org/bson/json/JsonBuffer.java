/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

interface JsonBuffer {
    public int getPosition();

    public int read();

    public void unread(int var1);

    public int mark();

    public void reset(int var1);

    public void discard(int var1);
}

