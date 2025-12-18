/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Command;
import java.util.Arrays;
import lombok.Generated;
import lombok.NonNull;

public class CommandContext {
    private final String name;
    private final String[] aliases;
    private final String description;

    public CommandContext(@NonNull Command command) {
        if (command == null) {
            throw new NullPointerException("command is marked non-null but is null");
        }
        this.name = command.name();
        this.aliases = command.aliases();
        this.description = command.description();
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String[] getAliases() {
        return this.aliases;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandContext)) {
            return false;
        }
        CommandContext other = (CommandContext)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getAliases(), other.getAliases())) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        return !(this$description == null ? other$description != null : !this$description.equals(other$description));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CommandContext;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        result = result * 59 + Arrays.deepHashCode(this.getAliases());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CommandContext(name=" + this.getName() + ", aliases=" + Arrays.deepToString(this.getAliases()) + ", description=" + this.getDescription() + ")";
    }

    @Generated
    public CommandContext(String name, String[] aliases, String description) {
        this.name = name;
        this.aliases = aliases;
        this.description = description;
    }
}

