/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.math.BigInteger;
import java.util.Optional;
import lombok.NonNull;

public class BigIntegerTransformer
implements ObjectTransformer<BigInteger> {
    @Override
    public Class<?> getGeneric() {
        return BigInteger.class;
    }

    @Override
    public Optional<BigInteger> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        try {
            BigInteger bigInteger = new BigInteger(input);
            return Optional.of(bigInteger);
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}

