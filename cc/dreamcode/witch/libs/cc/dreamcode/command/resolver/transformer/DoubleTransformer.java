/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.ParseUtil;
import java.util.Optional;
import lombok.NonNull;

public class DoubleTransformer
implements ObjectTransformer<Double> {
    @Override
    public Class<?> getGeneric() {
        return Double.class;
    }

    @Override
    public Optional<Double> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        return ParseUtil.parseDouble(input);
    }
}

