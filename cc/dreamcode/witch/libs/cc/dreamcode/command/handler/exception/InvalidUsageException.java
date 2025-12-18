/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import lombok.Generated;
import lombok.NonNull;

public class InvalidUsageException
extends RuntimeException {
    private final CommandMeta commandMeta;
    private final CommandInput commandInput;

    public InvalidUsageException(CommandMeta commandMeta, @NonNull CommandInput commandInput, @NonNull String cause) {
        super(cause);
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        this.commandMeta = commandMeta;
        this.commandInput = commandInput;
    }

    @Generated
    public CommandMeta getCommandMeta() {
        return this.commandMeta;
    }

    @Generated
    public CommandInput getCommandInput() {
        return this.commandInput;
    }
}

