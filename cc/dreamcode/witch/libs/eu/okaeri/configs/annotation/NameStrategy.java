/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.annotation;

import java.util.regex.Pattern;

public enum NameStrategy {
    IDENTITY("", ""),
    SNAKE_CASE("$1_$2", "(\\G(?!^)|\\b(?:[A-Z]{2}|[a-zA-Z][a-z]*))(?=[a-zA-Z]{2,}|\\d)([A-Z](?:[A-Z]|[a-z]*)|\\d+)"),
    HYPHEN_CASE("$1-$2", "(\\G(?!^)|\\b(?:[A-Z]{2}|[a-zA-Z][a-z]*))(?=[a-zA-Z]{2,}|\\d)([A-Z](?:[A-Z]|[a-z]*)|\\d+)");

    private final String replacement;
    private final Pattern regex;

    private NameStrategy(String replacement, String regex) {
        this.replacement = replacement;
        this.regex = Pattern.compile(regex);
    }

    public String getReplacement() {
        return this.replacement;
    }

    public Pattern getRegex() {
        return this.regex;
    }
}

