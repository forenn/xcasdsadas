/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.math.BigDecimal;
import java.util.Optional;
import lombok.NonNull;

public class BigDecimalTransformer
implements ObjectTransformer<BigDecimal> {
    @Override
    public Class<?> getGeneric() {
        return BigDecimal.class;
    }

    @Override
    public Optional<BigDecimal> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(input);
            return Optional.of(bigDecimal);
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}

