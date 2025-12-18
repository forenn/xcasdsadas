/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.SwitchCase;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.List;
import java.util.function.Function;

@Beta(value={Beta.Reason.CLIENT})
public class BranchesTerminal<T extends MqlValue, R extends MqlValue> {
    private final List<Function<T, SwitchCase<R>>> branches;
    private final Function<T, R> defaults;

    BranchesTerminal(List<Function<T, SwitchCase<R>>> branches, @Nullable Function<T, R> defaults) {
        this.branches = branches;
        this.defaults = defaults;
    }

    BranchesTerminal<T, R> withDefault(Function<T, R> defaults) {
        return new BranchesTerminal<T, R>(this.branches, defaults);
    }

    List<Function<T, SwitchCase<R>>> getBranches() {
        return this.branches;
    }

    @Nullable
    Function<T, R> getDefaults() {
        return this.defaults;
    }
}

