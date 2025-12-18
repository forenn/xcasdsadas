/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.slf4j.helpers;

import cc.dreamcode.witch.libs.org.slf4j.ILoggerFactory;
import cc.dreamcode.witch.libs.org.slf4j.Logger;
import cc.dreamcode.witch.libs.org.slf4j.helpers.NOPLogger;

public class NOPLoggerFactory
implements ILoggerFactory {
    public Logger getLogger(String name) {
        return NOPLogger.NOP_LOGGER;
    }
}

