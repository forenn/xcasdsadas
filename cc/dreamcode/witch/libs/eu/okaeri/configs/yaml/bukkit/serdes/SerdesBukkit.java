/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesRegistry;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackAttachmentResolver;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.ItemMetaSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.ItemStackSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.LocationSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.PotionEffectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.VectorSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.transformer.StringEnchantmentTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.transformer.StringPotionEffectTypeTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.transformer.StringTagTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.transformer.StringWorldTransformer;
import lombok.NonNull;

public class SerdesBukkit
implements OkaeriSerdesPack {
    @Override
    public void register(@NonNull SerdesRegistry registry) {
        if (registry == null) {
            throw new NullPointerException("registry is marked non-null but is null");
        }
        registry.register(new ItemMetaSerializer());
        registry.register(new ItemStackSerializer());
        registry.register(new ItemStackAttachmentResolver());
        registry.register(new LocationSerializer());
        registry.register(new PotionEffectSerializer());
        registry.register(new VectorSerializer());
        registry.register(new StringEnchantmentTransformer());
        registry.register(new StringPotionEffectTypeTransformer());
        SerdesBukkit.whenClass("org.bukkit.Tag", () -> registry.register(new StringTagTransformer()));
        registry.register(new StringWorldTransformer());
    }

    private static void whenClass(@NonNull String name, @NonNull Runnable runnable) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        try {
            Class.forName(name);
            runnable.run();
        } catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }
}

