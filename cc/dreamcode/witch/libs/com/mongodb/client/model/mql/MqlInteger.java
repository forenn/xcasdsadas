/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.Branches;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesTerminal;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDate;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlNumber;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValues;
import java.util.function.Function;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlInteger
extends MqlNumber {
    public MqlInteger multiply(MqlInteger var1);

    default public MqlInteger multiply(int other) {
        return this.multiply(MqlValues.of(other));
    }

    public MqlInteger add(MqlInteger var1);

    default public MqlInteger add(int other) {
        return this.add(MqlValues.of(other));
    }

    public MqlInteger subtract(MqlInteger var1);

    default public MqlInteger subtract(int other) {
        return this.subtract(MqlValues.of(other));
    }

    public MqlInteger max(MqlInteger var1);

    public MqlInteger min(MqlInteger var1);

    @Override
    public MqlInteger abs();

    public MqlDate millisecondsAsDate();

    public <R extends MqlValue> R passIntegerTo(Function<? super MqlInteger, ? extends R> var1);

    public <R extends MqlValue> R switchIntegerOn(Function<Branches<MqlInteger>, ? extends BranchesTerminal<MqlInteger, ? extends R>> var1);
}

