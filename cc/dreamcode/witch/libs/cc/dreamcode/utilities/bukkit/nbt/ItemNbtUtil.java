/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.VersionUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbt;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbtLegacy;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbtNewer;
import java.util.Map;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public final class ItemNbtUtil {
    private static final ItemNbt ITEM_NBT = VersionUtil.isSupported(14) ? new ItemNbtNewer() : new ItemNbtLegacy();
    private static Plugin plugin;

    public static Map<String, String> getValuesByPlugin(@NonNull Plugin plugin, @NonNull ItemStack itemStack) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return ITEM_NBT.getValues(plugin, itemStack);
    }

    public static Map<String, String> getValuesByPlugin(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return ITEM_NBT.getValues(plugin, itemStack);
    }

    public static Map<String, String> getValues(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return ITEM_NBT.getValues(itemStack);
    }

    public static Optional<String> getValueByPlugin(@NonNull Plugin plugin, @NonNull ItemStack itemStack, @NonNull String key) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return ITEM_NBT.getValue(plugin, itemStack, key);
    }

    public static Optional<String> getValueByPlugin(@NonNull ItemStack itemStack, @NonNull String key) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return ITEM_NBT.getValue(plugin, itemStack, key);
    }

    public static Optional<String> getValue(@NonNull ItemStack itemStack, @NonNull String key) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return ITEM_NBT.getValue(itemStack, key);
    }

    public static ItemStack setValue(@NonNull Plugin plugin, @NonNull ItemStack itemStack, @NonNull String key, @NonNull String value) {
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
        return ITEM_NBT.setValue(plugin, itemStack, key, value);
    }

    public static ItemStack setValue(@NonNull ItemStack itemStack, @NonNull String key, @NonNull String value) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return ITEM_NBT.setValue(plugin, itemStack, key, value);
    }

    public static void setPlugin(Plugin plugin) {
        ItemNbtUtil.plugin = plugin;
    }

    @Generated
    private ItemNbtUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

