/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordInitializer;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.DnsSrvRecordMonitor;

public interface DnsSrvRecordMonitorFactory {
    public DnsSrvRecordMonitor create(String var1, String var2, DnsSrvRecordInitializer var3);
}

