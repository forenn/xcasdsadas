/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.diagnostics;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.diagnostics.Logger;
import cc.dreamcode.witch.libs.org.bson.diagnostics.NoOpLogger;
import cc.dreamcode.witch.libs.org.bson.diagnostics.SLF4JLogger;

public final class Loggers {
    private static final String PREFIX = "cc.dreamcode.witch.libs.org.bson";
    private static final boolean USE_SLF4J = Loggers.shouldUseSLF4J();

    public static Logger getLogger(String suffix) {
        Assertions.notNull("suffix", suffix);
        if (suffix.startsWith(".") || suffix.endsWith(".")) {
            throw new IllegalArgumentException("The suffix can not start or end with a '.'");
        }
        String name = "cc.dreamcode.witch.libs.org.bson." + suffix;
        if (USE_SLF4J) {
            return new SLF4JLogger(name);
        }
        return new NoOpLogger(name);
    }

    private static boolean shouldUseSLF4J() {
        try {
            Class.forName("cc.dreamcode.witch.libs.org.slf4j.Logger");
            return true;
        } catch (ClassNotFoundException e) {
            java.util.logging.Logger.getLogger(PREFIX).warning(String.format("SLF4J not found on the classpath. Logging is disabled for the '%s' component", PREFIX));
            return false;
        }
    }

    private Loggers() {
    }
}

