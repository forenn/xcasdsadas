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
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.StringColorUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbtUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public class ItemBuilder {
    private ItemStack itemStack;

    public ItemBuilder(@NonNull Material material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        this.itemStack = new ItemStack(material);
    }

    public ItemBuilder(@NonNull Material material, int amount) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        this.itemStack = new ItemStack(material, amount);
    }

    public ItemBuilder(@NonNull ItemStack itemStack, boolean clone) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        this.itemStack = clone ? new ItemStack(itemStack) : itemStack;
    }

    public static ItemBuilder of(@NonNull Material material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        return new ItemBuilder(material);
    }

    public static ItemBuilder of(@NonNull Material material, int amount) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        return new ItemBuilder(material, amount);
    }

    public static ItemBuilder of(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return new ItemBuilder(itemStack, true);
    }

    public static ItemBuilder manipulate(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return new ItemBuilder(itemStack, false);
    }

    public ItemBuilder setAmount(int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }

    public ItemBuilder setType(@NonNull Material material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        this.itemStack.setType(material);
        return this;
    }

    public ItemBuilder setType(@NonNull ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return this.setType(itemStack, true);
    }

    public ItemBuilder setType(@NonNull ItemStack itemStack, boolean clone) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        ItemStack copy = clone ? new ItemStack(itemStack) : itemStack;
        copy.setAmount(this.itemStack.getAmount());
        if (this.itemStack.hasItemMeta()) {
            copy.setItemMeta(this.itemStack.getItemMeta());
        }
        this.itemStack = copy;
        return this;
    }

    public ItemBuilder withDurability(int durability) {
        this.itemStack.setDurability((short)durability);
        return this;
    }

    public ItemBuilder setName(@NonNull String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        itemMeta.setDisplayName(name);
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder startLoreWith(@NonNull List<String> lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasLore()) {
            itemMeta.setLore(new ListBuilder<String>().addAll(lore).addAll(Objects.requireNonNull(itemMeta.getLore())).build());
        } else {
            itemMeta.setLore(lore);
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder startLoreWith(@NonNull String ... lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        return this.startLoreWith(Arrays.asList(lore));
    }

    public ItemBuilder appendLore(@NonNull List<String> lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasLore()) {
            itemMeta.setLore(new ListBuilder().addAll(Objects.requireNonNull(itemMeta.getLore())).addAll(lore).build());
        } else {
            itemMeta.setLore(lore);
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder appendLore(@NonNull String ... lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        return this.appendLore(Arrays.asList(lore));
    }

    public ItemBuilder setLore(@NonNull List<String> lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        itemMeta.setLore(lore);
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder setLore(@NonNull String ... lore) {
        if (lore == null) {
            throw new NullPointerException("lore is marked non-null but is null");
        }
        return this.setLore(Arrays.asList(lore));
    }

    public ItemBuilder addEnchant(@NonNull Enchantment enchantment, int level, boolean ignoreLevelRestriction) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        itemMeta.addEnchant(enchantment, level, ignoreLevelRestriction);
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder addEnchant(@NonNull Enchantment enchantment, int level) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        return this.addEnchant(enchantment, level, true);
    }

    public ItemBuilder addFlags(@NonNull ItemFlag ... itemFlag) {
        if (itemFlag == null) {
            throw new NullPointerException("itemFlag is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        itemMeta.addItemFlags(itemFlag);
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder fixColors() {
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasDisplayName()) {
            itemMeta.setDisplayName(StringColorUtil.fixColor(itemMeta.getDisplayName()));
        }
        if (itemMeta.hasLore()) {
            itemMeta.setLore(Objects.requireNonNull(itemMeta.getLore()).stream().map(StringColorUtil::fixColor).collect(Collectors.toList()));
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder fixColors(@NonNull Map<String, Object> placeholders) {
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasDisplayName()) {
            String compiledMessage = StringColorUtil.fixColor(itemMeta.getDisplayName(), placeholders);
            itemMeta.setDisplayName(compiledMessage);
        }
        if (itemMeta.hasLore()) {
            itemMeta.setLore(Objects.requireNonNull(itemMeta.getLore()).stream().map(text -> StringColorUtil.fixColor(text, placeholders)).collect(Collectors.toList()));
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder fixColors(@NonNull Map<String, Object> placeholders, boolean colorizePlaceholders) {
        if (placeholders == null) {
            throw new NullPointerException("placeholders is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasDisplayName()) {
            String compiledMessage = StringColorUtil.fixColor(itemMeta.getDisplayName(), placeholders, colorizePlaceholders);
            itemMeta.setDisplayName(compiledMessage);
        }
        if (itemMeta.hasLore()) {
            itemMeta.setLore(Objects.requireNonNull(itemMeta.getLore()).stream().map(text -> StringColorUtil.fixColor(text, placeholders, colorizePlaceholders)).collect(Collectors.toList()));
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder breakColors() {
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        assert (itemMeta != null);
        if (itemMeta.hasDisplayName()) {
            itemMeta.setDisplayName(StringColorUtil.breakColor(itemMeta.getDisplayName()));
        }
        if (itemMeta.hasLore()) {
            itemMeta.setLore(Objects.requireNonNull(itemMeta.getLore()).stream().map(StringColorUtil::breakColor).collect(Collectors.toList()));
        }
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public ItemBuilder withCustomMeta(@NonNull Function<ItemMeta, ItemMeta> function) {
        if (function == null) {
            throw new NullPointerException("function is marked non-null but is null");
        }
        ItemMeta itemMeta = this.itemStack.getItemMeta();
        this.itemStack.setItemMeta(function.apply(itemMeta));
        return this;
    }

    public ItemBuilder withNbt(@NonNull String key, @NonNull String value) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.itemStack = ItemNbtUtil.setValue(this.itemStack, key, value);
        return this;
    }

    public ItemBuilder withNbt(@NonNull Plugin plugin, @NonNull String key, @NonNull String value) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.itemStack = ItemNbtUtil.setValue(plugin, this.itemStack, key, value);
        return this;
    }

    public ItemStack toItemStack() {
        return this.itemStack;
    }
}

