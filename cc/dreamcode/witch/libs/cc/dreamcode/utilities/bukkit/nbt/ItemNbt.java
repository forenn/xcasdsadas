/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt;

import java.util.Map;
import java.util.Optional;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public interface ItemNbt {
    public Map<String, String> getValues(@NonNull Plugin var1, @NonNull ItemStack var2);

    public Map<String, String> getValues(@NonNull ItemStack var1);

    default public Optional<String> getValue(@NonNull Plugin plugin, @NonNull ItemStack itemStack, @NonNull String key) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return this.getValues(plugin, itemStack).entrySet().stream().filter(entry -> ((String)entry.getKey()).equals(key) && !((String)entry.getValue()).isEmpty()).map(Map.Entry::getValue).findAny();
    }

    default public Optional<String> getValue(@NonNull ItemStack itemStack, @NonNull String key) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return this.getValues(itemStack).entrySet().stream().filter(entry -> ((String)entry.getKey()).equals(key) && !((String)entry.getValue()).isEmpty()).map(Map.Entry::getValue).findAny();
    }

    public ItemStack setValue(@NonNull Plugin var1, @NonNull ItemStack var2, @NonNull String var3, @NonNull String var4);
}

