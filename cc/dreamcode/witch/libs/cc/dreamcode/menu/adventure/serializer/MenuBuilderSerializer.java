/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.serializer;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import lombok.NonNull;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

public class MenuBuilderSerializer
implements ObjectSerializer<BukkitMenuBuilder> {
    @Override
    public boolean supports(@NonNull Class<? super BukkitMenuBuilder> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return BukkitMenuBuilder.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull BukkitMenuBuilder object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        if (!((InventoryType)object.getInventoryType()).equals((Object)InventoryType.CHEST)) {
            data.add("type", object.getInventoryType());
        }
        data.add("name", object.getName());
        if (((InventoryType)object.getInventoryType()).equals((Object)InventoryType.CHEST)) {
            data.add("rows", object.getRows());
        }
        data.addAsMap("items", object.getItems(), Integer.class, ItemStack.class);
    }

    @Override
    public BukkitMenuBuilder deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        if (data.containsKey("type")) {
            return new BukkitMenuBuilder(data.get("type", InventoryType.class), data.get("name", String.class), data.getAsMap("items", Integer.class, ItemStack.class));
        }
        return new BukkitMenuBuilder(data.get("name", String.class), data.get("rows", Integer.class), data.getAsMap("items", Integer.class, ItemStack.class));
    }
}

