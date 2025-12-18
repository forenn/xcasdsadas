/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.profile;

import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.CustomKey;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.PotionItemSize;
import cc.dreamcode.witch.potion.active.ActivePotion;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import cc.dreamcode.witch.upgrade.current.CurrentUpgrade;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.Generated;

public class Profile
extends Document {
    @CustomKey(value="player-name")
    private String name;
    @CustomKey(value="shop-reset-date")
    private long shopReset = 0L;
    @CustomKey(value="shop-item-ids")
    private List<String> shopItems = new ArrayList<String>();
    @CustomKey(value="shop-purchase-limits")
    private Map<PotionItemSize, Integer> shopLimits = new HashMap<PotionItemSize, Integer>();
    @CustomKey(value="active-potions")
    private Map<PotionItemEffect, ActivePotion> activePotions = new HashMap<PotionItemEffect, ActivePotion>();
    @CustomKey(value="upgrades-map")
    private Map<UpgradeItemEffect, CurrentUpgrade> currentUpgrades = new HashMap<UpgradeItemEffect, CurrentUpgrade>();

    public UUID getUniqueId() {
        return this.getPath().toUUID();
    }

    @Generated
    public Profile() {
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public long getShopReset() {
        return this.shopReset;
    }

    @Generated
    public List<String> getShopItems() {
        return this.shopItems;
    }

    @Generated
    public Map<PotionItemSize, Integer> getShopLimits() {
        return this.shopLimits;
    }

    @Generated
    public Map<PotionItemEffect, ActivePotion> getActivePotions() {
        return this.activePotions;
    }

    @Generated
    public Map<UpgradeItemEffect, CurrentUpgrade> getCurrentUpgrades() {
        return this.currentUpgrades;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setShopReset(long shopReset) {
        this.shopReset = shopReset;
    }

    @Generated
    public void setShopItems(List<String> shopItems) {
        this.shopItems = shopItems;
    }

    @Generated
    public void setShopLimits(Map<PotionItemSize, Integer> shopLimits) {
        this.shopLimits = shopLimits;
    }

    @Generated
    public void setActivePotions(Map<PotionItemEffect, ActivePotion> activePotions) {
        this.activePotions = activePotions;
    }

    @Generated
    public void setCurrentUpgrades(Map<UpgradeItemEffect, CurrentUpgrade> currentUpgrades) {
        this.currentUpgrades = currentUpgrades;
    }

    @Override
    @Generated
    public String toString() {
        return "Profile(name=" + this.getName() + ", shopReset=" + this.getShopReset() + ", shopItems=" + this.getShopItems() + ", shopLimits=" + this.getShopLimits() + ", activePotions=" + this.getActivePotions() + ", currentUpgrades=" + this.getCurrentUpgrades() + ")";
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Profile)) {
            return false;
        }
        Profile other = (Profile)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getShopReset() != other.getShopReset()) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        List<String> this$shopItems = this.getShopItems();
        List<String> other$shopItems = other.getShopItems();
        if (this$shopItems == null ? other$shopItems != null : !((Object)this$shopItems).equals(other$shopItems)) {
            return false;
        }
        Map<PotionItemSize, Integer> this$shopLimits = this.getShopLimits();
        Map<PotionItemSize, Integer> other$shopLimits = other.getShopLimits();
        if (this$shopLimits == null ? other$shopLimits != null : !((Object)this$shopLimits).equals(other$shopLimits)) {
            return false;
        }
        Map<PotionItemEffect, ActivePotion> this$activePotions = this.getActivePotions();
        Map<PotionItemEffect, ActivePotion> other$activePotions = other.getActivePotions();
        if (this$activePotions == null ? other$activePotions != null : !((Object)this$activePotions).equals(other$activePotions)) {
            return false;
        }
        Map<UpgradeItemEffect, CurrentUpgrade> this$currentUpgrades = this.getCurrentUpgrades();
        Map<UpgradeItemEffect, CurrentUpgrade> other$currentUpgrades = other.getCurrentUpgrades();
        return !(this$currentUpgrades == null ? other$currentUpgrades != null : !((Object)this$currentUpgrades).equals(other$currentUpgrades));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Profile;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $shopReset = this.getShopReset();
        result = result * 59 + (int)($shopReset >>> 32 ^ $shopReset);
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        List<String> $shopItems = this.getShopItems();
        result = result * 59 + ($shopItems == null ? 43 : ((Object)$shopItems).hashCode());
        Map<PotionItemSize, Integer> $shopLimits = this.getShopLimits();
        result = result * 59 + ($shopLimits == null ? 43 : ((Object)$shopLimits).hashCode());
        Map<PotionItemEffect, ActivePotion> $activePotions = this.getActivePotions();
        result = result * 59 + ($activePotions == null ? 43 : ((Object)$activePotions).hashCode());
        Map<UpgradeItemEffect, CurrentUpgrade> $currentUpgrades = this.getCurrentUpgrades();
        result = result * 59 + ($currentUpgrades == null ? 43 : ((Object)$currentUpgrades).hashCode());
        return result;
    }
}

