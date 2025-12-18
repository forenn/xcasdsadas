/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.upgrade;

import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import cc.dreamcode.witch.upgrade.UpgradeItemLevel;
import java.util.Map;
import lombok.Generated;
import org.bukkit.inventory.ItemStack;

public class UpgradeItem {
    private final ItemStack display;
    private final UpgradeItemEffect effect;
    private final Map<Integer, UpgradeItemLevel> levels;

    @Generated
    public UpgradeItem(ItemStack display, UpgradeItemEffect effect, Map<Integer, UpgradeItemLevel> levels) {
        this.display = display;
        this.effect = effect;
        this.levels = levels;
    }

    @Generated
    public ItemStack getDisplay() {
        return this.display;
    }

    @Generated
    public UpgradeItemEffect getEffect() {
        return this.effect;
    }

    @Generated
    public Map<Integer, UpgradeItemLevel> getLevels() {
        return this.levels;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpgradeItem)) {
            return false;
        }
        UpgradeItem other = (UpgradeItem)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ItemStack this$display = this.getDisplay();
        ItemStack other$display = other.getDisplay();
        if (this$display == null ? other$display != null : !this$display.equals(other$display)) {
            return false;
        }
        UpgradeItemEffect this$effect = this.getEffect();
        UpgradeItemEffect other$effect = other.getEffect();
        if (this$effect == null ? other$effect != null : !((Object)((Object)this$effect)).equals((Object)other$effect)) {
            return false;
        }
        Map<Integer, UpgradeItemLevel> this$levels = this.getLevels();
        Map<Integer, UpgradeItemLevel> other$levels = other.getLevels();
        return !(this$levels == null ? other$levels != null : !((Object)this$levels).equals(other$levels));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpgradeItem;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ItemStack $display = this.getDisplay();
        result = result * 59 + ($display == null ? 43 : $display.hashCode());
        UpgradeItemEffect $effect = this.getEffect();
        result = result * 59 + ($effect == null ? 43 : ((Object)((Object)$effect)).hashCode());
        Map<Integer, UpgradeItemLevel> $levels = this.getLevels();
        result = result * 59 + ($levels == null ? 43 : ((Object)$levels).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpgradeItem(display=" + this.getDisplay() + ", effect=" + (Object)((Object)this.getEffect()) + ", levels=" + this.getLevels() + ")";
    }
}

