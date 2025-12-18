/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.adventure.ColorProcessor;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;

public final class StringColorUtil {
    private static final char COLOR_CHAR = '\u00a7';
    private static final char ALT_COLOR_CHAR = '&';

    public static String fixColor(@NonNull String text) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        return ColorProcessor.process(text);
    }

    public static String fixColor(@NonNull String text, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, placeholders);
    }

    public static String fixColor(@NonNull String text, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, placeholders, colorizePlaceholders);
    }

    public static String fixColor(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, locale, placeholders);
    }

    public static String fixColor(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, locale, placeholders, colorizePlaceholders);
    }

    public static List<String> fixColor(@NonNull List<String> stringList) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        return stringList.stream().map(StringColorUtil::fixColor).collect(Collectors.toList());
    }

    public static List<String> fixColor(@NonNull List<String> stringList, @NonNull Map<String, Object> placeholders) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return stringList.stream().map(text -> StringColorUtil.fixColor(text, placeholders)).collect(Collectors.toList());
    }

    public static List<String> fixColor(@NonNull List<String> stringList, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return stringList.stream().map(text -> StringColorUtil.fixColor(text, placeholders, colorizePlaceholders)).collect(Collectors.toList());
    }

    public static List<String> fixColor(@NonNull List<String> stringList, @NonNull Locale locale, @NonNull Map<String, Object> placeholders) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return stringList.stream().map(text -> StringColorUtil.fixColor(text, locale, placeholders)).collect(Collectors.toList());
    }

    public static List<String> fixColor(@NonNull List<String> stringList, @NonNull Locale locale, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return stringList.stream().map(text -> StringColorUtil.fixColor(text, locale, placeholders, colorizePlaceholders)).collect(Collectors.toList());
    }

    public static List<String> fixColor(@NonNull String ... strings) {
        if (strings == null) {
            throw new NullPointerException("strings is marked non-null but is null");
        }
        return Arrays.stream(strings).map(StringColorUtil::fixColor).collect(Collectors.toList());
    }

    public static String breakColor(@NonNull String text) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        return text.replace("\u00a7", "&");
    }

    public static List<String> breakColor(@NonNull List<String> stringList) {
        if (stringList == null) {
            throw new NullPointerException("stringList is marked non-null but is null");
        }
        return stringList.stream().map(StringColorUtil::breakColor).collect(Collectors.toList());
    }

    public static List<String> breakColor(@NonNull String ... strings) {
        if (strings == null) {
            throw new NullPointerException("strings is marked non-null but is null");
        }
        return Arrays.stream(strings).map(StringColorUtil::breakColor).collect(Collectors.toList());
    }

    @Generated
    private StringColorUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

