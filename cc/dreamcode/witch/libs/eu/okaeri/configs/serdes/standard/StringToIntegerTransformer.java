/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsPair;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContext;
import java.math.BigDecimal;
import lombok.NonNull;

public class StringToIntegerTransformer
extends ObjectTransformer<String, Integer> {
    @Override
    public GenericsPair<String, Integer> getPair() {
        return this.genericsPair(String.class, Integer.class);
    }

    @Override
    public Integer transform(@NonNull String data, @NonNull SerdesContext serdesContext) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (serdesContext == null) {
            throw new NullPointerException("serdesContext is marked non-null but is null");
        }
        return new BigDecimal(data).intValueExact();
    }
}

