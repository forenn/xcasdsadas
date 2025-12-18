/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.exception;

public class OkaeriException
extends RuntimeException {
    public OkaeriException(String message) {
        super(message);
    }

    public OkaeriException(String message, Throwable cause) {
        super(message, cause);
    }

    public OkaeriException(Throwable cause) {
        super(cause);
    }
}

