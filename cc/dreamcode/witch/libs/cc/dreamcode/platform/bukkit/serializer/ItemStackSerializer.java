/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer.ItemMetaSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackFormat;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackSpecData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer.experimental.CraftItemStackSerializer;
import java.util.concurrent.atomic.AtomicReference;
import lombok.NonNull;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemStackSerializer
implements ObjectSerializer<ItemStack> {
    private static final ItemMetaSerializer ITEM_META_SERIALIZER = new ItemMetaSerializer();
    private static final CraftItemStackSerializer CRAFT_ITEM_STACK_SERIALIZER = new CraftItemStackSerializer();

    @Override
    public boolean supports(@NonNull Class<? super ItemStack> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ItemStack.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull ItemStack itemStack, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("material", itemStack.getType());
        if (itemStack.getAmount() != 1) {
            data.add("amount", itemStack.getAmount());
        }
        if (itemStack.getDurability() != 0) {
            data.add("durability", itemStack.getDurability());
        }
        if (!itemStack.hasItemMeta()) {
            return;
        }
        ItemStackFormat format = data.getContext().getAttachment(ItemStackSpecData.class).map(ItemStackSpecData::getFormat).orElse(ItemStackFormat.NATURAL);
        switch (format) {
            case NATURAL: {
                data.add("item-meta", (Object)itemStack.getItemMeta(), ItemMeta.class);
                break;
            }
            case COMPACT: {
                ITEM_META_SERIALIZER.serialize(itemStack.getItemMeta(), data, generics);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown format: " + (Object)((Object)format));
            }
        }
        DeserializationData deserializationData = new DeserializationData(data.asMap(), data.getConfigurer(), data.getContext());
        ItemStack deserializedStack = this.deserialize(deserializationData, generics);
        if (deserializedStack.equals((Object)itemStack)) {
            return;
        }
        data.clear();
        data.add("legacy", true);
        CRAFT_ITEM_STACK_SERIALIZER.serialize(itemStack, data, generics);
    }

    @Override
    public ItemStack deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        ItemMeta itemMeta;
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        if (data.containsKey("legacy")) {
            return CRAFT_ITEM_STACK_SERIALIZER.deserialize(data, generics);
        }
        String materialName = data.get("material", String.class);
        Material material = Material.valueOf((String)materialName);
        int amount = data.containsKey("amount") ? data.get("amount", Integer.class) : 1;
        short durability = data.containsKey("durability") ? data.get("durability", Short.class) : (short)0;
        ItemStackFormat format = data.getContext().getAttachment(ItemStackSpecData.class).map(ItemStackSpecData::getFormat).orElse(ItemStackFormat.NATURAL);
        switch (format) {
            case NATURAL: {
                if (data.containsKey("display-name")) {
                    itemMeta = ITEM_META_SERIALIZER.deserialize(data, generics);
                    break;
                }
                itemMeta = data.containsKey("item-meta") ? data.get("item-meta", ItemMeta.class) : null;
                break;
            }
            case COMPACT: {
                if (data.containsKey("item-meta")) {
                    itemMeta = data.get("item-meta", ItemMeta.class);
                    break;
                }
                itemMeta = ITEM_META_SERIALIZER.deserialize(data, generics);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown format: " + (Object)((Object)format));
            }
        }
        AtomicReference<ItemStack> itemStack = new AtomicReference<ItemStack>(new ItemStack(material, amount));
        itemStack.get().setItemMeta(itemMeta);
        itemStack.get().setDurability(durability);
        return itemStack.get();
    }
}

