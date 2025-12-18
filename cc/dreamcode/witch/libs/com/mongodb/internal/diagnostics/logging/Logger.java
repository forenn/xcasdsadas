/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.diagnostics.logging;

public interface Logger {
    public String getName();

    default public boolean isTraceEnabled() {
        return false;
    }

    default public void trace(String msg) {
    }

    default public void trace(String msg, Throwable t) {
    }

    default public boolean isDebugEnabled() {
        return false;
    }

    default public void debug(String msg) {
    }

    default public void debug(String msg, Throwable t) {
    }

    default public boolean isInfoEnabled() {
        return false;
    }

    default public void info(String msg) {
    }

    default public void info(String msg, Throwable t) {
    }

    default public boolean isWarnEnabled() {
        return false;
    }

    default public void warn(String msg) {
    }

    default public void warn(String msg, Throwable t) {
    }

    default public boolean isErrorEnabled() {
        return false;
    }

    default public void error(String msg) {
    }

    default public void error(String msg, Throwable t) {
    }
}

