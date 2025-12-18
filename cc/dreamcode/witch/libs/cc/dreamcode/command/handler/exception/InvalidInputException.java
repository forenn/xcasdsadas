/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception;

import lombok.Generated;
import lombok.NonNull;

public class InvalidInputException
extends RuntimeException {
    private final Class<?> requiringClass;
    private final String input;

    public InvalidInputException(@NonNull Class<?> requiringClass, @NonNull String input, @NonNull String cause) {
        super(cause);
        if (requiringClass == null) {
            throw new NullPointerException("requiringClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        this.requiringClass = requiringClass;
        this.input = input;
    }

    @Generated
    public Class<?> getRequiringClass() {
        return this.requiringClass;
    }

    @Generated
    public String getInput() {
        return this.input;
    }
}

