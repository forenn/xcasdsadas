/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.slf4j.event;

import cc.dreamcode.witch.libs.org.slf4j.Marker;
import cc.dreamcode.witch.libs.org.slf4j.event.Level;

public interface LoggingEvent {
    public Level getLevel();

    public Marker getMarker();

    public String getLoggerName();

    public String getMessage();

    public String getThreadName();

    public Object[] getArgumentArray();

    public long getTimeStamp();

    public Throwable getThrowable();
}

