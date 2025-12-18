/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.upgrade;

import lombok.Generated;

public class UpgradeItemLevel {
    private final String display;
    private final double power;
    private final int cost;
    private final String description;

    @Generated
    public UpgradeItemLevel(String display, double power, int cost, String description) {
        this.display = display;
        this.power = power;
        this.cost = cost;
        this.description = description;
    }

    @Generated
    public String getDisplay() {
        return this.display;
    }

    @Generated
    public double getPower() {
        return this.power;
    }

    @Generated
    public int getCost() {
        return this.cost;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpgradeItemLevel)) {
            return false;
        }
        UpgradeItemLevel other = (UpgradeItemLevel)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getPower(), other.getPower()) != 0) {
            return false;
        }
        if (this.getCost() != other.getCost()) {
            return false;
        }
        String this$display = this.getDisplay();
        String other$display = other.getDisplay();
        if (this$display == null ? other$display != null : !this$display.equals(other$display)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        return !(this$description == null ? other$description != null : !this$description.equals(other$description));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpgradeItemLevel;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $power = Double.doubleToLongBits(this.getPower());
        result = result * 59 + (int)($power >>> 32 ^ $power);
        result = result * 59 + this.getCost();
        String $display = this.getDisplay();
        result = result * 59 + ($display == null ? 43 : $display.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpgradeItemLevel(display=" + this.getDisplay() + ", power=" + this.getPower() + ", cost=" + this.getCost() + ", description=" + this.getDescription() + ")";
    }
}

