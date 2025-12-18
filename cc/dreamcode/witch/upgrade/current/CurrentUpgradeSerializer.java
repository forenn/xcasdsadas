/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.upgrade.current;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.upgrade.current.CurrentUpgrade;
import lombok.NonNull;

public class CurrentUpgradeSerializer
implements ObjectSerializer<CurrentUpgrade> {
    @Override
    public boolean supports(@NonNull Class<? super CurrentUpgrade> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return CurrentUpgrade.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull CurrentUpgrade object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("level", object.getLevel());
        data.add("current", object.getCurrent());
        data.add("power", object.getPower());
    }

    @Override
    public CurrentUpgrade deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        return new CurrentUpgrade(data.get("level", Integer.class), data.get("current", String.class), data.get("power", Double.class));
    }
}

