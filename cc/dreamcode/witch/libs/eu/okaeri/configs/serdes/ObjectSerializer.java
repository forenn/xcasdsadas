/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import lombok.NonNull;

public interface ObjectSerializer<T> {
    public static final String VALUE = "$$__value__$$";

    public boolean supports(@NonNull Class<? super T> var1);

    public void serialize(@NonNull T var1, @NonNull SerializationData var2, @NonNull GenericsDeclaration var3);

    public T deserialize(@NonNull DeserializationData var1, @NonNull GenericsDeclaration var2);
}

