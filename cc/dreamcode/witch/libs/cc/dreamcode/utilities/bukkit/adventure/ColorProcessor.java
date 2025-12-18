/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.adventure;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.VersionUtil;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.context.PlaceholderContext;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.CompiledMessage;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageField;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.Component;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.TextReplacementConfig;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.event.ClickEvent;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.MiniMessage;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class ColorProcessor {
    private static final Pattern ALL_TEXT_PATTERN = Pattern.compile(".*");
    private static final Pattern FIELD_PATTERN = Pattern.compile("\\{(?<content>[^}]+)}");
    private static final Pattern SECTION_COLOR_PATTERN = Pattern.compile("(?i)\u00a7([0-9A-FK-OR])");
    private static final Pattern LEGACY_RGB_PATTERN = Pattern.compile("&#([a-fA-F0-9]{6})");
    private static final Pattern URL_PATTERN = Pattern.compile("https?:\\/\\/(www\\.)?[a-zA-Z0-9\\-._~%]{1,256}\\.[a-zA-Z]{1,6}(\\/[a-zA-Z0-9\\-._~%!$&'()*+,;=:@/#?]*)?");
    private static final LegacyComponentSerializer SECTION_SERIALIZER = ((LegacyComponentSerializer.Builder)LegacyComponentSerializer.legacySection().toBuilder()).hexColors().useUnusualXRepeatedCharacterHexFormat().build();
    private static final LegacyComponentSerializer LEGACY_SECTION_SERIALIZER = LegacyComponentSerializer.legacySection();
    private static final LegacyComponentSerializer AMPERSAND_SERIALIZER = ((LegacyComponentSerializer.Builder)LegacyComponentSerializer.legacyAmpersand().toBuilder()).hexColors().useUnusualXRepeatedCharacterHexFormat().build();
    private static final LegacyComponentSerializer LEGACY_AMPERSAND_SERIALIZER = LegacyComponentSerializer.legacyAmpersand();
    private static final TextReplacementConfig AMPERSAND_REPLACEMENTS = (TextReplacementConfig)TextReplacementConfig.builder().match(ALL_TEXT_PATTERN).replacement((result, input) -> forceRgbSupport || VersionUtil.isSupported(16) ? AMPERSAND_SERIALIZER.deserialize(result.group()) : LEGACY_AMPERSAND_SERIALIZER.deserialize(result.group())).build();
    private static final TextReplacementConfig CLICKABLE_URL_REPLACEMENT = (TextReplacementConfig)TextReplacementConfig.builder().match(URL_PATTERN).replacement(url -> url.clickEvent(ClickEvent.openUrl(url.content()))).build();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.builder().preProcessor(text -> {
        String replaceText = text;
        replaceText = SECTION_COLOR_PATTERN.matcher(replaceText).replaceAll("&$1");
        replaceText = LEGACY_RGB_PATTERN.matcher(replaceText).replaceAll("<#$1>");
        return replaceText;
    }).postProcessor(component -> component.replaceText(CLICKABLE_URL_REPLACEMENT).replaceText(AMPERSAND_REPLACEMENTS)).build();
    private static final MiniMessage PLACEHOLDER_MINI_MESSAGE = MiniMessage.builder().preProcessor(text -> {
        String replaceText = text;
        replaceText = SECTION_COLOR_PATTERN.matcher(replaceText).replaceAll("&$1");
        replaceText = LEGACY_RGB_PATTERN.matcher(replaceText).replaceAll("<#$1>");
        return replaceText;
    }).tags(TagResolver.empty()).postProcessor(component -> component.replaceText(CLICKABLE_URL_REPLACEMENT)).build();
    private static final MiniMessage COLORIZED_PLACEHOLDER_MINI_MESSAGE = MiniMessage.builder().preProcessor(text -> {
        String replaceText = text;
        replaceText = SECTION_COLOR_PATTERN.matcher(replaceText).replaceAll("&$1");
        replaceText = LEGACY_RGB_PATTERN.matcher(replaceText).replaceAll("<#$1>");
        return replaceText;
    }).tags(TagResolver.builder().resolver(StandardTags.color()).resolver(StandardTags.decorations()).resolver(StandardTags.rainbow()).resolver(StandardTags.gradient()).resolver(StandardTags.transition()).build()).postProcessor(component -> component.replaceText(CLICKABLE_URL_REPLACEMENT).replaceText(AMPERSAND_REPLACEMENTS)).build();
    public static boolean forceRgbSupport = false;

    public static Component component(@NonNull String text) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        return MINI_MESSAGE.deserialize(text);
    }

    public static Component component(@NonNull String text, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.component(text, Locale.forLanguageTag("pl"), placeholders);
    }

    public static Component component(@NonNull String text, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.component(text, Locale.forLanguageTag("pl"), placeholders, colorizePlaceholders);
    }

    public static Component component(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.component(text, locale, placeholders, true);
    }

    public static Component component(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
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
        PlaceholderContext placeholderContext = StringUtil.getPlaceholders().contextOf(compiledMessage).with(placeholders);
        return ColorProcessor.component(text, placeholderContext, colorizePlaceholders);
    }

    private static Component component(@NonNull String text, @NonNull PlaceholderContext placeholderContext, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholderContext == null) {
            throw new NullPointerException("placeholderContext is marked non-null but is null");
        }
        Object component = MINI_MESSAGE.deserialize(text);
        Map<String, String> fields = ColorProcessor.renderFields(placeholderContext);
        TextReplacementConfig replacementConfig = ColorProcessor.replacementConfig(fields, colorizePlaceholders);
        return component.replaceText(replacementConfig);
    }

    public static String process(@NonNull String text) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        Object component = MINI_MESSAGE.deserialize(text);
        if (forceRgbSupport || VersionUtil.isSupported(16)) {
            return SECTION_SERIALIZER.serialize((Component)component);
        }
        return LEGACY_SECTION_SERIALIZER.serialize((Component)component);
    }

    public static String process(@NonNull String text, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, Locale.forLanguageTag("pl"), placeholders);
    }

    public static String process(@NonNull String text, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, Locale.forLanguageTag("pl"), placeholders, colorizePlaceholders);
    }

    public static String process(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        return ColorProcessor.process(text, locale, placeholders, true);
    }

    public static String process(@NonNull String text, @NonNull Locale locale, @NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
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
        PlaceholderContext placeholderContext = StringUtil.getPlaceholders().contextOf(compiledMessage).with(placeholders);
        return ColorProcessor.process(text, placeholderContext, colorizePlaceholders);
    }

    private static String process(@NonNull String text, @NonNull PlaceholderContext placeholderContext, boolean colorizePlaceholders) {
        if (text == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        if (placeholderContext == null) {
            throw new NullPointerException("placeholderContext is marked non-null but is null");
        }
        Object component = MINI_MESSAGE.deserialize(text);
        Map<String, String> fields = ColorProcessor.renderFields(placeholderContext);
        TextReplacementConfig replacementConfig = ColorProcessor.replacementConfig(fields, colorizePlaceholders);
        component = component.replaceText(replacementConfig);
        if (forceRgbSupport || VersionUtil.isSupported(16)) {
            return SECTION_SERIALIZER.serialize((Component)component);
        }
        return LEGACY_SECTION_SERIALIZER.serialize((Component)component);
    }

    private static Map<String, String> renderFields(@NonNull PlaceholderContext placeholderContext) {
        if (placeholderContext == null) {
            throw new NullPointerException("placeholderContext is marked non-null but is null");
        }
        return placeholderContext.renderFields().entrySet().stream().collect(Collectors.toMap(entry -> ((MessageField)entry.getKey()).getRaw(), Map.Entry::getValue));
    }

    private static TextReplacementConfig replacementConfig(@NonNull Map<String, String> replaceMap, boolean colorizePlaceholders) {
        if (replaceMap == null) {
            throw new NullPointerException("replaceMap is marked non-null but is null");
        }
        return (TextReplacementConfig)TextReplacementConfig.builder().match(FIELD_PATTERN).replacement((result, input) -> {
            String value = (String)replaceMap.get(result.group(1));
            if (colorizePlaceholders) {
                return COLORIZED_PLACEHOLDER_MINI_MESSAGE.deserialize(value);
            }
            return PLACEHOLDER_MINI_MESSAGE.deserialize(value);
        }).build();
    }

    public static void setForceRgbSupport(boolean forceRgbSupport) {
        ColorProcessor.forceRgbSupport = forceRgbSupport;
    }
}

