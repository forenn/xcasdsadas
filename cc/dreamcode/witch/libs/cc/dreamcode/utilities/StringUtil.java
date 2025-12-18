/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.Placeholders;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.CompiledMessage;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import lombok.NonNull;

public final class StringUtil {
    private static Placeholders placeholders = Placeholders.create(true);

    public static String join(List<String> stringList) {
        return StringUtil.join(stringList.toArray(new String[0]), "", 0, stringList.size());
    }

    public static String join(List<String> stringList, String separator) {
        return StringUtil.join(stringList.toArray(new String[0]), separator, 0, stringList.size());
    }

    public static String join(List<String> stringList, String separator, int from, int to) {
        return StringUtil.join(stringList.toArray(new String[0]), separator, from, to);
    }

    public static String join(String[] array) {
        return StringUtil.join(array, "", 0, array.length);
    }

    public static String join(String[] array, String separator) {
        return StringUtil.join(array, separator, 0, array.length);
    }

    public static String join(String[] array, String separator, int from, int to) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = from; i < to; ++i) {
            if (i > from) {
                stringBuilder.append(separator);
            }
            if (array[i] == null) continue;
            stringBuilder.append(array[i]);
        }
        return stringBuilder.toString();
    }

    public static String replace(@NonNull String text, @NonNull String from, @NonNull Object to) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (from == null) {
            throw new NullPointerException("from is marked non-null but is null");
        }
        if (to == null) {
            throw new NullPointerException("to is marked non-null but is null");
        }
        return StringUtil.replace(Locale.forLanguageTag("pl"), text, from, to);
    }

    public static String replace(@NonNull Locale locale, @NonNull String text, @NonNull String from, @NonNull Object to) {
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (from == null) {
            throw new NullPointerException("from is marked non-null but is null");
        }
        if (to == null) {
            throw new NullPointerException("to is marked non-null but is null");
        }
        CompiledMessage compiledMessage = CompiledMessage.of(locale, text);
        return placeholders.contextOf(compiledMessage).with(from, to).apply();
    }

    public static String replace(@NonNull String text, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return StringUtil.replace(text, Locale.forLanguageTag("pl"), placeholders);
    }

    public static String replace(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        CompiledMessage compiledMessage = CompiledMessage.of(locale, text);
        return StringUtil.placeholders.contextOf(compiledMessage).with(placeholders).apply();
    }

    public static Placeholders getPlaceholders() {
        return placeholders;
    }

    public static void setPlaceholders(@NonNull Placeholders placeholders) {
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        StringUtil.placeholders = placeholders;
    }

    @Generated
    private StringUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

