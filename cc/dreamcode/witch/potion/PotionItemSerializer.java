/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.potion;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.potion.PotionItem;
import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.PotionItemSize;
import java.time.Duration;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;

public class PotionItemSerializer
implements ObjectSerializer<PotionItem> {
    @Override
    public boolean supports(@NonNull Class<? super PotionItem> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return PotionItem.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull PotionItem object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("display-item", object.getItem());
        data.add("potion-size", (Object)object.getSize());
        data.add("potion-effect", (Object)object.getEffect());
        data.add("potion-power", object.getPower());
        data.add("slot-in-list-menu", object.getSlot());
        data.add("potion-duration", object.getDuration());
        data.add("is-reward-command", object.isRewardCommand());
        data.add("reward-command", object.getRewardCommand());
        data.add("money-price", object.getMoneyPrice());
        data.add("shard-price", object.getShardPrice());
    }

    @Override
    public PotionItem deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        return new PotionItem(data.get("display-item", ItemStack.class), data.get("potion-size", PotionItemSize.class), data.get("potion-effect", PotionItemEffect.class), data.get("potion-power", Double.class), data.get("slot-in-list-menu", Integer.class), data.get("potion-duration", Duration.class), data.get("is-reward-command", Boolean.class), data.get("reward-command", String.class), data.get("money-price", Integer.class), data.get("shard-price", Integer.class));
    }
}

