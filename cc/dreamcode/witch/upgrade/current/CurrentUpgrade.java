/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.upgrade.current;

import lombok.Generated;

public class CurrentUpgrade {
    private final int level;
    private final String current;
    private final double power;

    @Generated
    public CurrentUpgrade(int level, String current, double power) {
        this.level = level;
        this.current = current;
        this.power = power;
    }

    @Generated
    public int getLevel() {
        return this.level;
    }

    @Generated
    public String getCurrent() {
        return this.current;
    }

    @Generated
    public double getPower() {
        return this.power;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CurrentUpgrade)) {
            return false;
        }
        CurrentUpgrade other = (CurrentUpgrade)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getLevel() != other.getLevel()) {
            return false;
        }
        if (Double.compare(this.getPower(), other.getPower()) != 0) {
            return false;
        }
        String this$current = this.getCurrent();
        String other$current = other.getCurrent();
        return !(this$current == null ? other$current != null : !this$current.equals(other$current));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CurrentUpgrade;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getLevel();
        long $power = Double.doubleToLongBits(this.getPower());
        result = result * 59 + (int)($power >>> 32 ^ $power);
        String $current = this.getCurrent();
        result = result * 59 + ($current == null ? 43 : $current.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CurrentUpgrade(level=" + this.getLevel() + ", current=" + this.getCurrent() + ", power=" + this.getPower() + ")";
    }
}

