/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice;

import cc.dreamcode.witch.libs.cc.dreamcode.notice.NoticeType;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import lombok.NonNull;

public class Notice<R extends Notice<?>> {
    private final NoticeType noticeType;
    private final String noticeText;
    private Locale locale = Locale.forLanguageTag("pl");
    private int titleFadeIn = 10;
    private int titleStay = 20;
    private int titleFadeOut = 10;
    private final Map<String, Object> placeholders = new HashMap<String, Object>();

    public Notice(NoticeType noticeType, String ... noticeText) {
        this.noticeType = noticeType;
        if (noticeText.length == 1) {
            this.noticeText = noticeText[0];
            return;
        }
        this.noticeText = StringUtil.join(noticeText, Notice.lineSeparator());
    }

    public boolean placeholdersExists() {
        return !this.placeholders.isEmpty();
    }

    public Map<String, Object> getPlaceholders() {
        return Collections.unmodifiableMap(this.placeholders);
    }

    public R setLocale(Locale locale) {
        this.locale = locale;
        return (R)this;
    }

    public R with(@NonNull String from, @NonNull Object to) {
        if (from == null) {
            throw new NullPointerException("from is marked non-null but is null");
        }
        if (to == null) {
            throw new NullPointerException("to is marked non-null but is null");
        }
        this.placeholders.put(from, to);
        return (R)this;
    }

    public R with(@NonNull Map<String, Object> replaceMap) {
        if (replaceMap == null) {
            throw new NullPointerException("replaceMap is marked non-null but is null");
        }
        this.placeholders.putAll(replaceMap);
        return (R)this;
    }

    public R clearRender() {
        this.placeholders.clear();
        return (R)this;
    }

    public R setTitleFadeIn(int titleFadeIn) {
        this.titleFadeIn = titleFadeIn;
        return (R)this;
    }

    public R setTitleStay(int titleStay) {
        this.titleStay = titleStay;
        return (R)this;
    }

    public R setTitleFadeOut(int titleFadeOut) {
        this.titleFadeOut = titleFadeOut;
        return (R)this;
    }

    public static String lineSeparator() {
        return "%NEWLINE%";
    }

    @Generated
    public NoticeType getNoticeType() {
        return this.noticeType;
    }

    @Generated
    public String getNoticeText() {
        return this.noticeText;
    }

    @Generated
    public Locale getLocale() {
        return this.locale;
    }

    @Generated
    public int getTitleFadeIn() {
        return this.titleFadeIn;
    }

    @Generated
    public int getTitleStay() {
        return this.titleStay;
    }

    @Generated
    public int getTitleFadeOut() {
        return this.titleFadeOut;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Notice)) {
            return false;
        }
        Notice other = (Notice)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getTitleFadeIn() != other.getTitleFadeIn()) {
            return false;
        }
        if (this.getTitleStay() != other.getTitleStay()) {
            return false;
        }
        if (this.getTitleFadeOut() != other.getTitleFadeOut()) {
            return false;
        }
        NoticeType this$noticeType = this.getNoticeType();
        NoticeType other$noticeType = other.getNoticeType();
        if (this$noticeType == null ? other$noticeType != null : !((Object)((Object)this$noticeType)).equals((Object)other$noticeType)) {
            return false;
        }
        String this$noticeText = this.getNoticeText();
        String other$noticeText = other.getNoticeText();
        if (this$noticeText == null ? other$noticeText != null : !this$noticeText.equals(other$noticeText)) {
            return false;
        }
        Locale this$locale = this.getLocale();
        Locale other$locale = other.getLocale();
        if (this$locale == null ? other$locale != null : !((Object)this$locale).equals(other$locale)) {
            return false;
        }
        Map<String, Object> this$placeholders = this.getPlaceholders();
        Map<String, Object> other$placeholders = other.getPlaceholders();
        return !(this$placeholders == null ? other$placeholders != null : !((Object)this$placeholders).equals(other$placeholders));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Notice;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getTitleFadeIn();
        result = result * 59 + this.getTitleStay();
        result = result * 59 + this.getTitleFadeOut();
        NoticeType $noticeType = this.getNoticeType();
        result = result * 59 + ($noticeType == null ? 43 : ((Object)((Object)$noticeType)).hashCode());
        String $noticeText = this.getNoticeText();
        result = result * 59 + ($noticeText == null ? 43 : $noticeText.hashCode());
        Locale $locale = this.getLocale();
        result = result * 59 + ($locale == null ? 43 : ((Object)$locale).hashCode());
        Map<String, Object> $placeholders = this.getPlaceholders();
        result = result * 59 + ($placeholders == null ? 43 : ((Object)$placeholders).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Notice(noticeType=" + (Object)((Object)this.getNoticeType()) + ", noticeText=" + this.getNoticeText() + ", locale=" + this.getLocale() + ", titleFadeIn=" + this.getTitleFadeIn() + ", titleStay=" + this.getTitleStay() + ", titleFadeOut=" + this.getTitleFadeOut() + ", placeholders=" + this.getPlaceholders() + ")";
    }
}

