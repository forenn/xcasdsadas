/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.jetbrains.annotations.Nullable
 */
package cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.FieldParams;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageElement;
import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageFieldAccessor;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public class MessageField
implements MessageElement,
MessageFieldAccessor {
    private static final Pattern PATH_ELEMENT_PATTERN = Pattern.compile("^(?<name>[^\\s(]+)(?:\\((?<params>.*)\\))?$");
    private final Locale locale;
    private final String name;
    private final String source;
    @Nullable
    private final MessageField sub;
    @Nullable
    private String defaultValue;
    @Nullable
    private String metadataRaw;
    @Nullable
    private String paramsRaw;
    @Nullable
    private String raw;
    private String lastSubPath;
    private MessageField lastSub;
    private String[] metadataOptions;
    private FieldParams params;

    @Deprecated
    public static MessageField unknown() {
        return MessageField.of("unknown");
    }

    public static MessageField of(@NonNull String source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        return MessageField.of(Locale.ENGLISH, source);
    }

    public static MessageField of(@NonNull Locale locale, @NonNull String source) {
        if (locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        String[] parts = source.split("\\.");
        MessageField field = null;
        for (int i = parts.length - 1; i >= 0; --i) {
            String pathElement = parts[i];
            Matcher matcher = PATH_ELEMENT_PATTERN.matcher(pathElement);
            if (!matcher.find()) {
                throw new RuntimeException("invalid field path element: " + pathElement);
            }
            String fieldRealName = matcher.group("name");
            String fieldParams = matcher.group("params");
            field = new MessageField(locale, fieldRealName, source, field);
            field.setParamsRaw(fieldParams);
        }
        if (field != null) {
            MessageField lastSub = field.getLastSub();
            String lastSubPath = field.getLastSubPath();
            FieldParams fieldParams = field.getParams();
        }
        return field;
    }

    private static String lastSubPath(@NonNull MessageField field) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        MessageField last = field;
        StringBuilder out = new StringBuilder(field.getName());
        while (last.getSub() != null) {
            last = last.getSub();
            out.append(".").append(last.getName());
        }
        return out.toString();
    }

    public void setDefaultValue(@Nullable String defaultValue) {
        this.defaultValue = defaultValue;
        MessageField field = this;
        while (field.getSub() != null) {
            MessageField sub = field.getSub();
            sub.setDefaultValue(defaultValue);
            field = sub;
        }
    }

    public boolean hasSub() {
        return this.sub != null;
    }

    @Nullable
    public MessageField getLastSub() {
        if (this.sub == null) {
            return null;
        }
        if (this.lastSub == null) {
            MessageField last = this.sub;
            while (last.getSub() != null) {
                last = last.getSub();
            }
            this.lastSub = last;
        }
        return this.lastSub;
    }

    public String getLastSubPath() {
        if (this.lastSubPath == null) {
            this.lastSubPath = MessageField.lastSubPath(this);
        }
        return this.lastSubPath;
    }

    public void setMetadataRaw(@Nullable String metadataRaw) {
        this.metadataRaw = metadataRaw;
        MessageField field = this;
        while (field.getSub() != null) {
            MessageField sub = field.getSub();
            sub.setMetadataRaw(metadataRaw);
            sub.updateMetadataOptionsCache();
            field = sub;
        }
        this.updateMetadataOptionsCache();
    }

    public void updateMetadataOptionsCache() {
        if (this.metadataRaw == null) {
            return;
        }
        this.metadataOptions = MessageField.splitPartsWithEscape(this.metadataRaw);
    }

    public FieldParams getParams() {
        if (this.paramsRaw == null) {
            this.params = FieldParams.empty(this.name);
        }
        if (this.params == null) {
            this.params = FieldParams.of(this.name, MessageField.splitPartsWithEscape(this.paramsRaw));
        }
        return this.params;
    }

    private static String[] splitPartsWithEscape(String text) {
        String[] options = text.split("(?<!\\\\)(?:;|,)");
        for (int i = 0; i < options.length; ++i) {
            options[i] = options[i].replace("\\,", ",").replace("\\;", ";");
        }
        return options;
    }

    @Override
    public Locale locale() {
        return this.getLocale();
    }

    @Override
    public FieldParams params() {
        return this.getParams();
    }

    @Override
    public MessageField unsafe() {
        return this;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getName() {
        return this.name;
    }

    public String getSource() {
        return this.source;
    }

    @Nullable
    public MessageField getSub() {
        return this.sub;
    }

    @Nullable
    public String getDefaultValue() {
        return this.defaultValue;
    }

    @Nullable
    public String getMetadataRaw() {
        return this.metadataRaw;
    }

    @Nullable
    public String getParamsRaw() {
        return this.paramsRaw;
    }

    @Nullable
    public String getRaw() {
        return this.raw;
    }

    public String[] getMetadataOptions() {
        return this.metadataOptions;
    }

    public void setParamsRaw(@Nullable String paramsRaw) {
        this.paramsRaw = paramsRaw;
    }

    public void setRaw(@Nullable String raw) {
        this.raw = raw;
    }

    public void setLastSubPath(String lastSubPath) {
        this.lastSubPath = lastSubPath;
    }

    public void setLastSub(MessageField lastSub) {
        this.lastSub = lastSub;
    }

    public void setMetadataOptions(String[] metadataOptions) {
        this.metadataOptions = metadataOptions;
    }

    public void setParams(FieldParams params) {
        this.params = params;
    }

    public String toString() {
        return "MessageField(locale=" + this.getLocale() + ", name=" + this.getName() + ", source=" + this.getSource() + ", sub=" + this.getSub() + ", defaultValue=" + this.getDefaultValue() + ", metadataRaw=" + this.getMetadataRaw() + ", paramsRaw=" + this.getParamsRaw() + ", raw=" + this.getRaw() + ", lastSubPath=" + this.getLastSubPath() + ", lastSub=" + this.getLastSub() + ", metadataOptions=" + Arrays.deepToString(this.getMetadataOptions()) + ", params=" + this.getParams() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessageField)) {
            return false;
        }
        MessageField other = (MessageField)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Locale this$locale = this.getLocale();
        Locale other$locale = other.getLocale();
        if (this$locale == null ? other$locale != null : !((Object)this$locale).equals(other$locale)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$source = this.getSource();
        String other$source = other.getSource();
        if (this$source == null ? other$source != null : !this$source.equals(other$source)) {
            return false;
        }
        MessageField this$sub = this.getSub();
        MessageField other$sub = other.getSub();
        if (this$sub == null ? other$sub != null : !((Object)this$sub).equals(other$sub)) {
            return false;
        }
        String this$defaultValue = this.getDefaultValue();
        String other$defaultValue = other.getDefaultValue();
        if (this$defaultValue == null ? other$defaultValue != null : !this$defaultValue.equals(other$defaultValue)) {
            return false;
        }
        String this$metadataRaw = this.getMetadataRaw();
        String other$metadataRaw = other.getMetadataRaw();
        if (this$metadataRaw == null ? other$metadataRaw != null : !this$metadataRaw.equals(other$metadataRaw)) {
            return false;
        }
        String this$paramsRaw = this.getParamsRaw();
        String other$paramsRaw = other.getParamsRaw();
        if (this$paramsRaw == null ? other$paramsRaw != null : !this$paramsRaw.equals(other$paramsRaw)) {
            return false;
        }
        String this$lastSubPath = this.getLastSubPath();
        String other$lastSubPath = other.getLastSubPath();
        if (this$lastSubPath == null ? other$lastSubPath != null : !this$lastSubPath.equals(other$lastSubPath)) {
            return false;
        }
        MessageField this$lastSub = this.getLastSub();
        MessageField other$lastSub = other.getLastSub();
        if (this$lastSub == null ? other$lastSub != null : !((Object)this$lastSub).equals(other$lastSub)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getMetadataOptions(), other.getMetadataOptions())) {
            return false;
        }
        FieldParams this$params = this.getParams();
        FieldParams other$params = other.getParams();
        return !(this$params == null ? other$params != null : !((Object)this$params).equals(other$params));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MessageField;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Locale $locale = this.getLocale();
        result = result * 59 + ($locale == null ? 43 : ((Object)$locale).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $source = this.getSource();
        result = result * 59 + ($source == null ? 43 : $source.hashCode());
        MessageField $sub = this.getSub();
        result = result * 59 + ($sub == null ? 43 : ((Object)$sub).hashCode());
        String $defaultValue = this.getDefaultValue();
        result = result * 59 + ($defaultValue == null ? 43 : $defaultValue.hashCode());
        String $metadataRaw = this.getMetadataRaw();
        result = result * 59 + ($metadataRaw == null ? 43 : $metadataRaw.hashCode());
        String $paramsRaw = this.getParamsRaw();
        result = result * 59 + ($paramsRaw == null ? 43 : $paramsRaw.hashCode());
        String $lastSubPath = this.getLastSubPath();
        result = result * 59 + ($lastSubPath == null ? 43 : $lastSubPath.hashCode());
        MessageField $lastSub = this.getLastSub();
        result = result * 59 + ($lastSub == null ? 43 : ((Object)$lastSub).hashCode());
        result = result * 59 + Arrays.deepHashCode(this.getMetadataOptions());
        FieldParams $params = this.getParams();
        result = result * 59 + ($params == null ? 43 : ((Object)$params).hashCode());
        return result;
    }

    private MessageField(Locale locale, String name, String source, @Nullable MessageField sub) {
        this.locale = locale;
        this.name = name;
        this.source = source;
        this.sub = sub;
    }
}

