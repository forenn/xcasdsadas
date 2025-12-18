/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics;

import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.IMetricsTracker;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.PoolStats;

public interface MetricsTrackerFactory {
    public IMetricsTracker create(String var1, PoolStats var2);
}

