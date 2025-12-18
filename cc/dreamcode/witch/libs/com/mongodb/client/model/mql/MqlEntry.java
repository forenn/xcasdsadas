/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Sealed;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlString;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;

@Sealed
@Beta(value={Beta.Reason.CLIENT})
public interface MqlEntry<T extends MqlValue>
extends MqlValue {
    public MqlString getKey();

    public T getValue();

    public MqlEntry<T> setValue(T var1);

    public MqlEntry<T> setKey(MqlString var1);
}

