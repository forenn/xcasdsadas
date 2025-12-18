/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.BranchesIntermediary;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlArray;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlBoolean;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDate;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlDocument;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlExpression;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlInteger;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlMap;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlNumber;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlString;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.SwitchCase;
import java.util.ArrayList;
import java.util.function.Function;

@Beta(value={Beta.Reason.CLIENT})
public final class Branches<T extends MqlValue> {
    Branches() {
    }

    private static <T extends MqlValue, R extends MqlValue> BranchesIntermediary<T, R> with(Function<T, SwitchCase<R>> switchCase) {
        ArrayList v = new ArrayList();
        v.add(switchCase);
        return new BranchesIntermediary(v);
    }

    private static <T extends MqlValue> MqlExpression<?> mqlEx(T value) {
        return (MqlExpression)value;
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> is(Function<? super T, MqlBoolean> predicate, Function<? super T, ? extends R> mapping) {
        Assertions.notNull("predicate", predicate);
        Assertions.notNull("mapping", mapping);
        return Branches.with(value -> new SwitchCase<MqlValue>((MqlBoolean)predicate.apply(value), (MqlValue)mapping.apply(value)));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> eq(T v, Function<? super T, ? extends R> mapping) {
        Assertions.notNull("v", v);
        Assertions.notNull("mapping", mapping);
        return this.is(value -> value.eq((MqlValue)v), mapping);
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> lt(T v, Function<? super T, ? extends R> mapping) {
        Assertions.notNull("v", v);
        Assertions.notNull("mapping", mapping);
        return this.is(value -> value.lt((MqlValue)v), mapping);
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> lte(T v, Function<? super T, ? extends R> mapping) {
        Assertions.notNull("v", v);
        Assertions.notNull("mapping", mapping);
        return this.is(value -> value.lte((MqlValue)v), mapping);
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isBoolean(Function<? super MqlBoolean, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isBoolean(), v -> (MqlValue)mapping.apply((MqlBoolean)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isNumber(Function<? super MqlNumber, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isNumber(), v -> (MqlValue)mapping.apply((MqlNumber)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isInteger(Function<? super MqlInteger, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isInteger(), v -> (MqlValue)mapping.apply((MqlInteger)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isString(Function<? super MqlString, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isString(), v -> (MqlValue)mapping.apply((MqlString)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isDate(Function<? super MqlDate, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isDate(), v -> (MqlValue)mapping.apply((MqlDate)v));
    }

    public <R extends MqlValue, Q extends MqlValue> BranchesIntermediary<T, R> isArray(Function<? super MqlArray<Q>, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isArray(), v -> (MqlValue)mapping.apply((MqlArray)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isDocument(Function<? super MqlDocument, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isDocumentOrMap(), v -> (MqlValue)mapping.apply((MqlDocument)v));
    }

    public <R extends MqlValue, Q extends MqlValue> BranchesIntermediary<T, R> isMap(Function<? super MqlMap<Q>, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isDocumentOrMap(), v -> (MqlValue)mapping.apply((MqlMap)v));
    }

    public <R extends MqlValue> BranchesIntermediary<T, R> isNull(Function<? super MqlValue, ? extends R> mapping) {
        Assertions.notNull("mapping", mapping);
        return this.is(v -> Branches.mqlEx(v).isNull(), v -> (MqlValue)mapping.apply((MqlValue)v));
    }
}

