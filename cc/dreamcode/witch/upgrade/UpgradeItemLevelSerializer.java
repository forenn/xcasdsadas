/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.upgrade;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.upgrade.UpgradeItemLevel;
import lombok.NonNull;

public class UpgradeItemLevelSerializer
implements ObjectSerializer<UpgradeItemLevel> {
    @Override
    public boolean supports(@NonNull Class<? super UpgradeItemLevel> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return UpgradeItemLevel.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull UpgradeItemLevel object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("display-value", object.getDisplay());
        data.add("power", object.getPower());
        data.add("shard-cost", object.getCost());
        data.add("description", object.getDescription());
    }

    @Override
    public UpgradeItemLevel deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        return new UpgradeItemLevel(data.get("display-value", String.class), data.get("power", Double.class), data.get("shard-cost", Integer.class), data.get("description", String.class));
    }
}

