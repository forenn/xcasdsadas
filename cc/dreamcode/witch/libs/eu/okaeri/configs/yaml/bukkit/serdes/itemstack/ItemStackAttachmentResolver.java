/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesAnnotationResolver;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackSpec;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackSpecData;
import java.lang.reflect.Field;
import java.util.Optional;
import lombok.NonNull;

public class ItemStackAttachmentResolver
implements SerdesAnnotationResolver<ItemStackSpec, ItemStackSpecData> {
    @Override
    public Class<ItemStackSpec> getAnnotationType() {
        return ItemStackSpec.class;
    }

    @Override
    public Optional<ItemStackSpecData> resolveAttachment(@NonNull Field field, @NonNull ItemStackSpec annotation) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        if (annotation == null) {
            throw new NullPointerException("annotation is marked non-null but is null");
        }
        return Optional.of(ItemStackSpecData.of(annotation.format()));
    }
}

