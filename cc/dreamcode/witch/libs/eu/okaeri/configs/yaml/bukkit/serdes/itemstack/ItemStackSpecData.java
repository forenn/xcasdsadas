/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContextAttachment;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackFormat;

public final class ItemStackSpecData
implements SerdesContextAttachment {
    private final ItemStackFormat format;

    private ItemStackSpecData(ItemStackFormat format) {
        this.format = format;
    }

    public static ItemStackSpecData of(ItemStackFormat format) {
        return new ItemStackSpecData(format);
    }

    public ItemStackFormat getFormat() {
        return this.format;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ItemStackSpecData)) {
            return false;
        }
        ItemStackSpecData other = (ItemStackSpecData)o;
        ItemStackFormat this$format = this.getFormat();
        ItemStackFormat other$format = other.getFormat();
        return !(this$format == null ? other$format != null : !((Object)((Object)this$format)).equals((Object)other$format));
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ItemStackFormat $format = this.getFormat();
        result = result * 59 + ($format == null ? 43 : ((Object)((Object)$format)).hashCode());
        return result;
    }

    public String toString() {
        return "ItemStackSpecData(format=" + (Object)((Object)this.getFormat()) + ")";
    }
}

