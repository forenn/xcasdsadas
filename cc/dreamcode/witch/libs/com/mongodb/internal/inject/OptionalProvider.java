/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.inject;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import java.util.Optional;

@ThreadSafe
public interface OptionalProvider<T> {
    public Optional<T> optional();
}

