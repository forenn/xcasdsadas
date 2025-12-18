/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import lombok.NonNull;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PotionEffectSerializer
implements ObjectSerializer<PotionEffect> {
    @Override
    public boolean supports(@NonNull Class<? super PotionEffect> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return PotionEffect.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull PotionEffect potionEffect, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (potionEffect == null) {
            throw new NullPointerException("potionEffect is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("amplifier", potionEffect.getAmplifier());
        data.add("duration", potionEffect.getDuration());
        data.add("type", (Object)potionEffect.getType(), PotionEffectType.class);
    }

    @Override
    public PotionEffect deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        int amplifier = data.get("amplifier", Integer.class);
        int duration = data.get("duration", Integer.class);
        PotionEffectType potionEffectType = data.get("type", PotionEffectType.class);
        return new PotionEffect(potionEffectType, duration, amplifier);
    }
}

