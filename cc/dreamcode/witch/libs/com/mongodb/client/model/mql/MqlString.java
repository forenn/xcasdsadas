/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.Branches;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesTerminal;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDate;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlInteger;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValues;
import java.util.function.Function;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlString
extends MqlValue {
    public MqlString toLower();

    public MqlString toUpper();

    public MqlString append(MqlString var1);

    public MqlInteger length();

    public MqlInteger lengthBytes();

    public MqlString substr(MqlInteger var1, MqlInteger var2);

    default public MqlString substr(int start, int length) {
        return this.substr(MqlValues.of(start), MqlValues.of(length));
    }

    public MqlString substrBytes(MqlInteger var1, MqlInteger var2);

    default public MqlString substrBytes(int start, int length) {
        return this.substrBytes(MqlValues.of(start), MqlValues.of(length));
    }

    public MqlInteger parseInteger();

    public MqlDate parseDate();

    public MqlDate parseDate(MqlString var1);

    public MqlDate parseDate(MqlString var1, MqlString var2);

    public <R extends MqlValue> R passStringTo(Function<? super MqlString, ? extends R> var1);

    public <R extends MqlValue> R switchStringOn(Function<Branches<MqlString>, ? extends BranchesTerminal<MqlString, ? extends R>> var1);
}

