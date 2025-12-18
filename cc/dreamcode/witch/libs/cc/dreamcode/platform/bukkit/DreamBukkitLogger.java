/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamLogger;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Generated;

public class DreamBukkitLogger
implements DreamLogger {
    private final Logger logger;

    @Override
    public void info(String text) {
        this.logger.info(text);
    }

    @Override
    public void debug(String text) {
        this.logger.info("[DEBUG] " + text);
    }

    @Override
    public void warning(String text) {
        this.logger.warning(text);
    }

    @Override
    public void error(String text) {
        this.logger.severe(text);
    }

    @Override
    public void error(String text, Throwable throwable) {
        this.logger.log(Level.SEVERE, text, throwable);
    }

    @Generated
    public DreamBukkitLogger(Logger logger) {
        this.logger = logger;
    }
}

