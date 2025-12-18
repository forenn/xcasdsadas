/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.object;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.object.Duo;
import java.util.function.Consumer;
import lombok.Generated;

public class MutableDuo<A, B> {
    private A first;
    private B second;

    public MutableDuo<A, B> then(Consumer<MutableDuo<A, B>> after) {
        after.accept(this);
        return this;
    }

    public Duo<A, B> immutable() {
        return Duo.of(this.first, this.second);
    }

    @Generated
    public A getFirst() {
        return this.first;
    }

    @Generated
    public B getSecond() {
        return this.second;
    }

    @Generated
    public void setFirst(A first) {
        this.first = first;
    }

    @Generated
    public void setSecond(B second) {
        this.second = second;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MutableDuo)) {
            return false;
        }
        MutableDuo other = (MutableDuo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        A this$first = this.getFirst();
        A other$first = other.getFirst();
        if (this$first == null ? other$first != null : !this$first.equals(other$first)) {
            return false;
        }
        B this$second = this.getSecond();
        B other$second = other.getSecond();
        return !(this$second == null ? other$second != null : !this$second.equals(other$second));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof MutableDuo;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        A $first = this.getFirst();
        result = result * 59 + ($first == null ? 43 : $first.hashCode());
        B $second = this.getSecond();
        result = result * 59 + ($second == null ? 43 : $second.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "MutableDuo(first=" + this.getFirst() + ", second=" + this.getSecond() + ")";
    }

    @Generated
    private MutableDuo(A first, B second) {
        this.first = first;
        this.second = second;
    }

    @Generated
    public static <A, B> MutableDuo<A, B> of(A first, B second) {
        return new MutableDuo<A, B>(first, second);
    }
}

