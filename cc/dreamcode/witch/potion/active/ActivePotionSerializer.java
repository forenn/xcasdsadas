/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.potion.active;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.potion.active.ActivePotion;
import lombok.NonNull;

public class ActivePotionSerializer
implements ObjectSerializer<ActivePotion> {
    @Override
    public boolean supports(@NonNull Class<? super ActivePotion> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ActivePotion.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull ActivePotion object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("id", object.getId());
        data.add("potion-power", object.getPower());
        data.add("expires", object.getExpire());
    }

    @Override
    public ActivePotion deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        return new ActivePotion(data.get("id", String.class), data.get("potion-power", Double.class), data.get("expires", Long.class));
    }
}

