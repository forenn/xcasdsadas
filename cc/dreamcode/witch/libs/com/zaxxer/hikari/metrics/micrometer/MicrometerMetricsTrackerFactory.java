/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.MeterRegistry
 */
package cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.micrometer;

import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.IMetricsTracker;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.MetricsTrackerFactory;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.PoolStats;
import cc.dreamcode.witch.libs.com.zaxxer.hikari.metrics.micrometer.MicrometerMetricsTracker;
import io.micrometer.core.instrument.MeterRegistry;

public class MicrometerMetricsTrackerFactory
implements MetricsTrackerFactory {
    private final MeterRegistry registry;

    public MicrometerMetricsTrackerFactory(MeterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public IMetricsTracker create(String poolName, PoolStats poolStats) {
        return new MicrometerMetricsTracker(poolName, poolStats, this.registry);
    }
}

