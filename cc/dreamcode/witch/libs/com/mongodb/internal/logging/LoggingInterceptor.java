/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.logging;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.internal.logging.LogMessage;

@FunctionalInterface
@ThreadSafe
public interface LoggingInterceptor {
    public void intercept(LogMessage var1);
}

