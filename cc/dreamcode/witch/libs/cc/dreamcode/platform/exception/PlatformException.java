/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.exception;

public class PlatformException
extends RuntimeException {
    public PlatformException(String text) {
        super(text);
    }

    public PlatformException(Throwable throwable) {
        super(throwable);
    }

    public PlatformException(String text, Throwable throwable) {
        super(text, throwable);
    }
}

