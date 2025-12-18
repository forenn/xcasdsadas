/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Tag
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.transformer;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsPair;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.BidirectionalTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContext;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.Tag;

public class StringTagTransformer
extends BidirectionalTransformer<String, Tag> {
    private final Map<String, Tag> tagMap = new HashMap<String, Tag>();

    public StringTagTransformer() {
        for (Field field : Tag.class.getFields()) {
            Tag tag;
            if (!Tag.class.isAssignableFrom(field.getType()) || !Modifier.isStatic(field.getModifiers()) || (tag = (Tag)field.get(null)) == null) continue;
            this.tagMap.put(tag.getKey().toString(), tag);
        }
    }

    @Override
    public GenericsPair<String, Tag> getPair() {
        return this.genericsPair(String.class, Tag.class);
    }

    @Override
    public Tag leftToRight(@NonNull String data, @NonNull SerdesContext context) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        Tag tag = this.tagMap.get(data);
        if (tag == null) {
            throw new IllegalArgumentException("Unknown tag: " + data);
        }
        return tag;
    }

    @Override
    public String rightToLeft(Tag data, @NonNull SerdesContext context) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        return data.getKey().toString();
    }
}

