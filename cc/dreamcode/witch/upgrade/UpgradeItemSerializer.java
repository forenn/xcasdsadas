/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.upgrade;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.upgrade.UpgradeItem;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import cc.dreamcode.witch.upgrade.UpgradeItemLevel;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;

public class UpgradeItemSerializer
implements ObjectSerializer<UpgradeItem> {
    @Override
    public boolean supports(@NonNull Class<? super UpgradeItem> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return UpgradeItem.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull UpgradeItem object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("display-item", object.getDisplay());
        data.add("upgrade-effect", (Object)object.getEffect());
        data.add("upgrade-levels", object.getLevels());
    }

    @Override
    public UpgradeItem deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        return new UpgradeItem(data.get("display-item", ItemStack.class), data.get("upgrade-effect", UpgradeItemEffect.class), data.getAsMap("upgrade-levels", Integer.class, UpgradeItemLevel.class));
    }
}

