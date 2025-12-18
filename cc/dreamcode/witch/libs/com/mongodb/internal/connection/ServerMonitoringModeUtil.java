/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ServerMonitoringMode;

public final class ServerMonitoringModeUtil {
    public static String getValue(ServerMonitoringMode serverMonitoringMode) {
        return serverMonitoringMode.name().toLowerCase();
    }

    public static ServerMonitoringMode fromString(String serverMonitoringMode) {
        for (ServerMonitoringMode mode : ServerMonitoringMode.values()) {
            if (!serverMonitoringMode.equalsIgnoreCase(mode.name())) continue;
            return mode;
        }
        throw new IllegalArgumentException(String.format("'%s' is not a valid %s", serverMonitoringMode, ServerMonitoringMode.class.getSimpleName()));
    }

    private ServerMonitoringModeUtil() {
    }
}

