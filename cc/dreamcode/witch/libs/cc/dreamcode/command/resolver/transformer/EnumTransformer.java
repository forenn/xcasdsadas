/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import java.util.Optional;
import lombok.NonNull;

public class EnumTransformer
implements ObjectTransformer<Enum> {
    @Override
    public Class<?> getGeneric() {
        return Enum.class;
    }

    @Override
    public Optional<Enum> transform(@NonNull Class<?> type, @NonNull String input) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        Class<?> enumClass = type;
        try {
            return Optional.of(Enum.valueOf(enumClass, input));
        } catch (Exception e) {
            for (Enum enumConstant : (Enum[])enumClass.getEnumConstants()) {
                if (!enumConstant.name().equalsIgnoreCase(input)) continue;
                return Optional.of(enumConstant);
            }
            return Optional.empty();
        }
    }
}

