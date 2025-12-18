/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.potion.active;

import lombok.Generated;

public class ActivePotion {
    private final String id;
    private final double power;
    private final long expire;

    @Generated
    public ActivePotion(String id, double power, long expire) {
        this.id = id;
        this.power = power;
        this.expire = expire;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public double getPower() {
        return this.power;
    }

    @Generated
    public long getExpire() {
        return this.expire;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ActivePotion)) {
            return false;
        }
        ActivePotion other = (ActivePotion)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getPower(), other.getPower()) != 0) {
            return false;
        }
        if (this.getExpire() != other.getExpire()) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        return !(this$id == null ? other$id != null : !this$id.equals(other$id));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ActivePotion;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $power = Double.doubleToLongBits(this.getPower());
        result = result * 59 + (int)($power >>> 32 ^ $power);
        long $expire = this.getExpire();
        result = result * 59 + (int)($expire >>> 32 ^ $expire);
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ActivePotion(id=" + this.getId() + ", power=" + this.getPower() + ", expire=" + this.getExpire() + ")";
    }
}

