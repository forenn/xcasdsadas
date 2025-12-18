/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal;

import cc.dreamcode.witch.libs.org.bson.ByteBuf;

public final class ResourceUtil {
    public static void release(Iterable<? extends ByteBuf> buffers) {
        buffers.forEach(buffer -> {
            if (buffer != null) {
                buffer.release();
            }
        });
    }

    private ResourceUtil() {
    }
}

