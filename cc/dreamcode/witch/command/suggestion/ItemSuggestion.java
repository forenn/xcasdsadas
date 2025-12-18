/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.command.suggestion;

import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.annotation.SuggestionKey;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.potion.PotionItem;
import cc.dreamcode.witch.potion.PotionItemSize;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;

@SuggestionKey(value="@item-list")
public class ItemSuggestion
implements SuggestionSupplier {
    private final PluginConfig pluginConfig;

    @Override
    public List<String> supply(@NonNull Class<?> paramType) {
        if (paramType == null) {
            throw new NullPointerException("paramType is marked non-null but is null");
        }
        return this.pluginConfig.potionList.entrySet().stream().filter(item -> !((PotionItem)item.getValue()).getSize().equals((Object)PotionItemSize.OTHER)).map(Map.Entry::getKey).collect(Collectors.toList());
    }

    @Inject
    @Generated
    public ItemSuggestion(PluginConfig pluginConfig) {
        this.pluginConfig = pluginConfig;
    }
}

