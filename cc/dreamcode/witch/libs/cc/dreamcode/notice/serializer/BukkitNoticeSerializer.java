/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice.serializer;

import cc.dreamcode.witch.libs.cc.dreamcode.notice.NoticeType;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNotice;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import java.util.Locale;
import lombok.NonNull;

public class BukkitNoticeSerializer
implements ObjectSerializer<BukkitNotice> {
    @Override
    public boolean supports(@NonNull Class<? super BukkitNotice> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return BukkitNotice.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull BukkitNotice object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("type", (Object)object.getNoticeType(), NoticeType.class);
        data.add("text", (Object)object.getNoticeText(), String.class);
        if (!object.getLocale().equals(Locale.forLanguageTag("pl"))) {
            data.add("locale", object.getLocale().toLanguageTag());
        }
        if (object.getTitleFadeIn() != 10) {
            data.add("title-fade-in", object.getTitleFadeIn());
        }
        if (object.getTitleStay() != 20) {
            data.add("title-stay", object.getTitleStay());
        }
        if (object.getTitleFadeOut() != 10) {
            data.add("title-fade-out", object.getTitleFadeOut());
        }
    }

    @Override
    public BukkitNotice deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        BukkitNotice bukkitNotice = new BukkitNotice(data.get("type", NoticeType.class), data.get("text", String.class));
        if (data.containsKey("locale")) {
            bukkitNotice.setLocale(Locale.forLanguageTag(data.get("locale", String.class)));
        }
        if (data.containsKey("title-fade-in")) {
            bukkitNotice.setTitleFadeIn(data.get("title-fade-in", Integer.class));
        }
        if (data.containsKey("title-stay")) {
            bukkitNotice.setTitleStay(data.get("title-stay", Integer.class));
        }
        if (data.containsKey("title-fade-out")) {
            bukkitNotice.setTitleFadeOut(data.get("title-fade-out", Integer.class));
        }
        return bukkitNotice;
    }
}

