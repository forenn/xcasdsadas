/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Material
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemMetaSerializer
implements ObjectSerializer<ItemMeta> {
    @Override
    public boolean supports(@NonNull Class<? super ItemMeta> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ItemMeta.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull ItemMeta itemMeta, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (itemMeta == null) {
            throw new NullPointerException("itemMeta is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        if (itemMeta.hasDisplayName()) {
            data.add("display-name", itemMeta.getDisplayName());
        }
        if (itemMeta.hasLore()) {
            data.addCollection("lore", itemMeta.getLore(), String.class);
        }
        if (!itemMeta.getEnchants().isEmpty()) {
            data.addAsMap("enchantments", itemMeta.getEnchants(), Enchantment.class, Integer.class);
        }
        if (!itemMeta.getItemFlags().isEmpty()) {
            data.addCollection("item-flags", itemMeta.getItemFlags(), ItemFlag.class);
        }
        try {
            Method methodHasCustomModelData = ItemMeta.class.getMethod("hasCustomModelData", new Class[0]);
            boolean hasCustomModelData = (Boolean)methodHasCustomModelData.invoke(itemMeta, new Object[0]);
            if (hasCustomModelData) {
                Method methodGetCustomModelData = ItemMeta.class.getMethod("getCustomModelData", new Class[0]);
                int getCustomModelData = (Integer)methodGetCustomModelData.invoke(itemMeta, new Object[0]);
                data.add("model-id", (Object)getCustomModelData, Integer.class);
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            // empty catch block
        }
    }

    @Override
    public ItemMeta deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        String displayName = data.get("display-name", String.class);
        List lore = data.containsKey("lore") ? data.getAsList("lore", String.class) : Collections.emptyList();
        Map<Enchantment, Integer> enchantments = data.containsKey("enchantments") ? data.getAsMap("enchantments", Enchantment.class, Integer.class) : Collections.emptyMap();
        List<ItemFlag> itemFlags = data.containsKey("item-flags") ? data.getAsList("item-flags", ItemFlag.class) : Collections.emptyList();
        ItemMeta itemMeta = new ItemStack(Material.COBBLESTONE).getItemMeta();
        if (itemMeta == null) {
            throw new IllegalStateException("Cannot extract empty ItemMeta from COBBLESTONE");
        }
        if (displayName != null) {
            itemMeta.setDisplayName(displayName);
        }
        itemMeta.setLore(lore);
        enchantments.forEach((enchantment, level) -> itemMeta.addEnchant(enchantment, level.intValue(), true));
        itemMeta.addItemFlags(itemFlags.toArray(new ItemFlag[0]));
        if (data.containsKey("model-id")) {
            try {
                int customModelData = data.get("model-id", Integer.class);
                Method method = ItemMeta.class.getMethod("setCustomModelData", Integer.class);
                method.invoke(itemMeta, customModelData);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
                // empty catch block
            }
        }
        return itemMeta;
    }
}

