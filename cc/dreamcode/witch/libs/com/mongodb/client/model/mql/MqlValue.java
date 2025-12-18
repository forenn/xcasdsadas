/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.Branches;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesTerminal;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlArray;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlBoolean;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDate;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDocument;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlInteger;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlMap;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlNumber;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlString;
import java.util.function.Function;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlValue {
    public boolean equals(Object var1);

    public MqlBoolean eq(MqlValue var1);

    public MqlBoolean ne(MqlValue var1);

    public MqlBoolean gt(MqlValue var1);

    public MqlBoolean gte(MqlValue var1);

    public MqlBoolean lt(MqlValue var1);

    public MqlBoolean lte(MqlValue var1);

    public MqlBoolean isBooleanOr(MqlBoolean var1);

    public MqlNumber isNumberOr(MqlNumber var1);

    public MqlInteger isIntegerOr(MqlInteger var1);

    public MqlString isStringOr(MqlString var1);

    public MqlDate isDateOr(MqlDate var1);

    public <T extends MqlValue> MqlArray<T> isArrayOr(MqlArray<? extends T> var1);

    public <T extends MqlDocument> T isDocumentOr(T var1);

    public <T extends MqlValue> MqlMap<T> isMapOr(MqlMap<? extends T> var1);

    public MqlString asString();

    public <R extends MqlValue> R passTo(Function<? super MqlValue, ? extends R> var1);

    public <R extends MqlValue> R switchOn(Function<Branches<MqlValue>, ? extends BranchesTerminal<MqlValue, ? extends R>> var1);
}

