/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.NamespacedKey
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.persistence.PersistentDataType
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbt;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class ItemNbtNewer
implements ItemNbt {
    @Override
    public Map<String, String> getValues(@NonNull Plugin plugin, @NonNull ItemStack itemStack) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        MapBuilder mapBuilder = new MapBuilder();
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return mapBuilder.build();
        }
        itemMeta.getPersistentDataContainer().getKeys().stream().filter(namespacedKey -> namespacedKey.getNamespace().equals(plugin.getName().toLowerCase(Locale.ROOT))).forEach(namespacedKey -> mapBuilder.put(namespacedKey.getKey(), (String)itemMeta.getPersistentDataContainer().get(namespacedKey, PersistentDataType.STRING)));
        return mapBuilder.build();
    }

    @Override
    public Map<String, String> getValues(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        MapBuilder mapBuilder = new MapBuilder();
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return mapBuilder.build();
        }
        itemMeta.getPersistentDataContainer().getKeys().forEach(namespacedKey -> mapBuilder.put(namespacedKey.getKey(), (String)itemMeta.getPersistentDataContainer().get(namespacedKey, PersistentDataType.STRING)));
        return mapBuilder.build();
    }

    @Override
    public ItemStack setValue(@NonNull Plugin plugin, @NonNull ItemStack itemStack, @NonNull String key, @NonNull String value) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        itemMeta.getPersistentDataContainer().set(new NamespacedKey(plugin, key), PersistentDataType.STRING, (Object)value);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Generated
    public ItemNbtNewer() {
    }
}

