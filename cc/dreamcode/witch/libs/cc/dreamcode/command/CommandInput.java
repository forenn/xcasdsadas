/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import lombok.Generated;
import lombok.NonNull;

public class CommandInput {
    private final String label;
    private final String[] arguments;
    private final boolean spaceAtTheEnd;

    public CommandInput(@NonNull String input) {
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        String[] params = input.replace("/", "").split(" ");
        if (params.length == 0) {
            throw new RuntimeException("Parse params cannot be empty (input)");
        }
        this.label = params[0];
        this.arguments = new String[params.length - 1];
        System.arraycopy(params, 1, this.arguments, 0, this.arguments.length);
        this.spaceAtTheEnd = input.endsWith(" ");
    }

    public String[] getParams() {
        String[] params = new String[this.arguments.length + 1];
        params[0] = this.label;
        System.arraycopy(this.arguments, 0, params, 1, this.arguments.length);
        return params;
    }

    @Generated
    public String getLabel() {
        return this.label;
    }

    @Generated
    public String[] getArguments() {
        return this.arguments;
    }

    @Generated
    public boolean isSpaceAtTheEnd() {
        return this.spaceAtTheEnd;
    }

    @Generated
    public CommandInput(String label, String[] arguments, boolean spaceAtTheEnd) {
        this.label = label;
        this.arguments = arguments;
        this.spaceAtTheEnd = spaceAtTheEnd;
    }
}

