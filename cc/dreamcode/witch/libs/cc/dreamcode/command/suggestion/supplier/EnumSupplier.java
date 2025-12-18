/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier;

import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lombok.NonNull;

public class EnumSupplier
implements SuggestionSupplier {
    @Override
    public List<String> supply(@NonNull Class<?> paramType) {
        if (paramType == null) {
            throw new NullPointerException("paramType is marked non-null but is null");
        }
        if (!Enum.class.isAssignableFrom(paramType)) {
            throw new RuntimeException("Parameter is not Enum class (" + paramType.getSimpleName() + ")");
        }
        Class<?> enumClass = paramType;
        return Arrays.stream((Enum[])enumClass.getEnumConstants()).map(scan -> scan.name().toLowerCase()).collect(Collectors.toList());
    }
}

