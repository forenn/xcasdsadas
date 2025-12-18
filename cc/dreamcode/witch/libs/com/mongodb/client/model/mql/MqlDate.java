/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.Branches;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesTerminal;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlInteger;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlString;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import java.util.function.Function;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlDate
extends MqlValue {
    public MqlInteger year(MqlString var1);

    public MqlInteger month(MqlString var1);

    public MqlInteger dayOfMonth(MqlString var1);

    public MqlInteger dayOfWeek(MqlString var1);

    public MqlInteger dayOfYear(MqlString var1);

    public MqlInteger hour(MqlString var1);

    public MqlInteger minute(MqlString var1);

    public MqlInteger second(MqlString var1);

    public MqlInteger week(MqlString var1);

    public MqlInteger millisecond(MqlString var1);

    public MqlString asString(MqlString var1, MqlString var2);

    public <R extends MqlValue> R passDateTo(Function<? super MqlDate, ? extends R> var1);

    public <R extends MqlValue> R switchDateOn(Function<Branches<MqlDate>, ? extends BranchesTerminal<MqlDate, ? extends R>> var1);
}

