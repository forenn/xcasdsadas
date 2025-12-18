/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.Branches;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesTerminal;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlInteger;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValues;
import java.util.function.Function;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlNumber
extends MqlValue {
    public MqlNumber multiply(MqlNumber var1);

    default public MqlNumber multiply(Number other) {
        Assertions.notNull("other", other);
        return this.multiply(MqlValues.numberToMqlNumber(other));
    }

    public MqlNumber divide(MqlNumber var1);

    default public MqlNumber divide(Number other) {
        Assertions.notNull("other", other);
        return this.divide(MqlValues.numberToMqlNumber(other));
    }

    public MqlNumber add(MqlNumber var1);

    default public MqlNumber add(Number other) {
        Assertions.notNull("other", other);
        return this.add(MqlValues.numberToMqlNumber(other));
    }

    public MqlNumber subtract(MqlNumber var1);

    default public MqlNumber subtract(Number other) {
        Assertions.notNull("other", other);
        return this.subtract(MqlValues.numberToMqlNumber(other));
    }

    public MqlNumber max(MqlNumber var1);

    public MqlNumber min(MqlNumber var1);

    public MqlInteger round();

    public MqlNumber round(MqlInteger var1);

    public MqlNumber abs();

    public <R extends MqlValue> R passNumberTo(Function<? super MqlNumber, ? extends R> var1);

    public <R extends MqlValue> R switchNumberOn(Function<Branches<MqlNumber>, ? extends BranchesTerminal<MqlNumber, ? extends R>> var1);
}

