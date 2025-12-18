/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;

public class BooleanTransformer
implements ObjectTransformer<Boolean> {
    private final List<String> trueValues = ListBuilder.of("true", "yes", "y", "1", "tak", "si");
    private final List<String> falseValues = ListBuilder.of("false", "no", "n", "0", "nie", "nah");

    @Override
    public Class<?> getGeneric() {
        return Boolean.class;
    }

    @Override
    public Optional<Boolean> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        if (this.trueValues.contains(input)) {
            return Optional.of(Boolean.TRUE);
        }
        if (this.falseValues.contains(input)) {
            return Optional.of(Boolean.FALSE);
        }
        return Optional.empty();
    }
}

