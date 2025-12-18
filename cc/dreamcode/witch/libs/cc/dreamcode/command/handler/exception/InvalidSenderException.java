/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;

public class InvalidSenderException
extends RuntimeException {
    private final List<DreamSender.Type> requireType;

    public InvalidSenderException(@NonNull List<DreamSender.Type> requireType, @NonNull String cause) {
        super(cause);
        if (requireType == null) {
            throw new NullPointerException("requireType is marked non-null but is null");
        }
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        this.requireType = requireType;
    }

    @Generated
    public List<DreamSender.Type> getRequireType() {
        return this.requireType;
    }
}

