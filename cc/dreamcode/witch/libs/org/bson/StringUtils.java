/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import java.util.Arrays;
import java.util.stream.Collectors;

final class StringUtils {
    @SafeVarargs
    public static <T> String join(String delimiter, T ... values) {
        return Arrays.stream(values).map(String::valueOf).collect(Collectors.joining(delimiter));
    }

    private StringUtils() {
    }
}

