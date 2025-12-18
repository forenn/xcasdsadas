/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.potion;

import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.PotionItemSize;
import java.time.Duration;
import lombok.Generated;
import org.bukkit.inventory.ItemStack;

public class PotionItem {
    private final ItemStack item;
    private final PotionItemSize size;
    private final PotionItemEffect effect;
    private final double power;
    private final int slot;
    private final Duration duration;
    private final boolean isRewardCommand;
    private final String rewardCommand;
    private final int moneyPrice;
    private final int shardPrice;

    @Generated
    public PotionItem(ItemStack item, PotionItemSize size, PotionItemEffect effect, double power, int slot, Duration duration, boolean isRewardCommand, String rewardCommand, int moneyPrice, int shardPrice) {
        this.item = item;
        this.size = size;
        this.effect = effect;
        this.power = power;
        this.slot = slot;
        this.duration = duration;
        this.isRewardCommand = isRewardCommand;
        this.rewardCommand = rewardCommand;
        this.moneyPrice = moneyPrice;
        this.shardPrice = shardPrice;
    }

    @Generated
    public ItemStack getItem() {
        return this.item;
    }

    @Generated
    public PotionItemSize getSize() {
        return this.size;
    }

    @Generated
    public PotionItemEffect getEffect() {
        return this.effect;
    }

    @Generated
    public double getPower() {
        return this.power;
    }

    @Generated
    public int getSlot() {
        return this.slot;
    }

    @Generated
    public Duration getDuration() {
        return this.duration;
    }

    @Generated
    public boolean isRewardCommand() {
        return this.isRewardCommand;
    }

    @Generated
    public String getRewardCommand() {
        return this.rewardCommand;
    }

    @Generated
    public int getMoneyPrice() {
        return this.moneyPrice;
    }

    @Generated
    public int getShardPrice() {
        return this.shardPrice;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PotionItem)) {
            return false;
        }
        PotionItem other = (PotionItem)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getPower(), other.getPower()) != 0) {
            return false;
        }
        if (this.getSlot() != other.getSlot()) {
            return false;
        }
        String this$isRewardCommand = this.getRewardCommand();
        String other$isRewardCommand = other.getRewardCommand();
        if (this$isRewardCommand == null ? other$isRewardCommand != null : !this$isRewardCommand.equals(other$isRewardCommand)) {
            return false;
        }
        if (this.getMoneyPrice() != other.getMoneyPrice()) {
            return false;
        }
        if (this.getShardPrice() != other.getShardPrice()) {
            return false;
        }
        ItemStack this$item = this.getItem();
        ItemStack other$item = other.getItem();
        if (this$item == null ? other$item != null : !this$item.equals(other$item)) {
            return false;
        }
        PotionItemSize this$size = this.getSize();
        PotionItemSize other$size = other.getSize();
        if (this$size == null ? other$size != null : !((Object)((Object)this$size)).equals((Object)other$size)) {
            return false;
        }
        PotionItemEffect this$effect = this.getEffect();
        PotionItemEffect other$effect = other.getEffect();
        if (this$effect == null ? other$effect != null : !((Object)((Object)this$effect)).equals((Object)other$effect)) {
            return false;
        }
        Duration this$duration = this.getDuration();
        Duration other$duration = other.getDuration();
        if (this$duration == null ? other$duration != null : !((Object)this$duration).equals(other$duration)) {
            return false;
        }
        String this$rewardCommand = this.getRewardCommand();
        String other$rewardCommand = other.getRewardCommand();
        return !(this$rewardCommand == null ? other$rewardCommand != null : !this$rewardCommand.equals(other$rewardCommand));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof PotionItem;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $power = Double.doubleToLongBits(this.getPower());
        result = result * 59 + (int)($power >>> 32 ^ $power);
        result = result * 59 + this.getSlot();
        String $isRewardCommand = this.getRewardCommand();
        result = result * 59 + ($isRewardCommand == null ? 43 : $isRewardCommand.hashCode());
        result = result * 59 + this.getMoneyPrice();
        result = result * 59 + this.getShardPrice();
        ItemStack $item = this.getItem();
        result = result * 59 + ($item == null ? 43 : $item.hashCode());
        PotionItemSize $size = this.getSize();
        result = result * 59 + ($size == null ? 43 : ((Object)((Object)$size)).hashCode());
        PotionItemEffect $effect = this.getEffect();
        result = result * 59 + ($effect == null ? 43 : ((Object)((Object)$effect)).hashCode());
        Duration $duration = this.getDuration();
        result = result * 59 + ($duration == null ? 43 : ((Object)$duration).hashCode());
        String $rewardCommand = this.getRewardCommand();
        result = result * 59 + ($rewardCommand == null ? 43 : $rewardCommand.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "PotionItem(item=" + this.getItem() + ", size=" + (Object)((Object)this.getSize()) + ", effect=" + (Object)((Object)this.getEffect()) + ", power=" + this.getPower() + ", slot=" + this.getSlot() + ", duration=" + this.getDuration() + ", isRewardCommand=" + this.getRewardCommand() + ", rewardCommand=" + this.getRewardCommand() + ", moneyPrice=" + this.getMoneyPrice() + ", shardPrice=" + this.getShardPrice() + ")";
    }
}

