/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.ClassUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.VersionUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class ItemNbtLegacy
implements ItemNbt {
    private final Method asNMSCopyMethod;
    private final Method asBukkitCopyMethod;
    private final Method hasItemTagMethod;
    private final Method getItemTagMethod;
    private final Method setItemTagMethod;
    private final Method getItemKeySet;
    private final Method getItemStringMethod;
    private final Method setItemStringMethod;
    private final Constructor<?> nbtCompoundConstructor;

    public ItemNbtLegacy() {
        String version = VersionUtil.getStringVersion().orElseThrow(() -> new RuntimeException("Cannot resolve nms version"));
        Class<?> craftItemStackClass = ClassUtil.getClass("org.bukkit.craftbukkit." + version + ".inventory.CraftItemStack").orElseThrow(() -> new RuntimeException("Cannot resolve craftbukkit CraftItemStack class"));
        Class<?> itemStackClass = ClassUtil.getClass("net.minecraft.server." + version + ".ItemStack").orElseThrow(() -> new RuntimeException("Cannot resolve minecraft-server ItemStack class"));
        Class<?> nbtTagCompoundClass = ClassUtil.getClass("net.minecraft.server." + version + ".NBTTagCompound").orElseThrow(() -> new RuntimeException("Cannot resolve minecraft-server NBTTagCompound class"));
        try {
            this.asNMSCopyMethod = craftItemStackClass.getMethod("asNMSCopy", ItemStack.class);
            this.asBukkitCopyMethod = craftItemStackClass.getMethod("asBukkitCopy", itemStackClass);
            this.hasItemTagMethod = itemStackClass.getMethod("hasTag", new Class[0]);
            this.getItemTagMethod = itemStackClass.getMethod("getTag", new Class[0]);
            this.setItemTagMethod = itemStackClass.getMethod("setTag", nbtTagCompoundClass);
            this.getItemKeySet = nbtTagCompoundClass.getMethod("c", new Class[0]);
            this.getItemStringMethod = nbtTagCompoundClass.getMethod("getString", String.class);
            this.setItemStringMethod = nbtTagCompoundClass.getMethod("setString", String.class, String.class);
            this.nbtCompoundConstructor = nbtTagCompoundClass.getDeclaredConstructor(new Class[0]);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Cannot find method/constuctor", e);
        }
    }

    @Override
    public Map<String, String> getValues(@NonNull Plugin plugin, @NonNull ItemStack itemStack) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return this.getValues(itemStack);
    }

    @Override
    public Map<String, String> getValues(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        Object nmsCopy = this.asNMSCopyMethod.invoke(null, itemStack);
        Object itemCompound = this.getItemCompound(nmsCopy);
        Set keys = (Set)this.getItemKeySet.invoke(itemCompound, new Object[0]);
        MapBuilder mapBuilder = new MapBuilder();
        for (String key : keys) {
            Optional.ofNullable((String)this.getItemStringMethod.invoke(itemCompound, key)).ifPresent(s -> mapBuilder.put(key, s));
        }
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
        Object nmsCopy = this.asNMSCopyMethod.invoke(null, itemStack);
        Object itemCompound = this.getItemCompound(nmsCopy);
        this.setItemStringMethod.invoke(itemCompound, key, value);
        this.setItemTagMethod.invoke(nmsCopy, itemCompound);
        return (ItemStack)this.asBukkitCopyMethod.invoke(null, nmsCopy);
    }

    private Object getItemCompound(@NonNull Object nmsCopy) {
        if (nmsCopy == null) {
            throw new NullPointerException("nmsCopy is marked non-null but is null");
        }
        return (Boolean)this.hasItemTagMethod.invoke(nmsCopy, new Object[0]) != false ? this.getItemTagMethod.invoke(nmsCopy, new Object[0]) : this.nbtCompoundConstructor.newInstance(new Object[0]);
    }
}

