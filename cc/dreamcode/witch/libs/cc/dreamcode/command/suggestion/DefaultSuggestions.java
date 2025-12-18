/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.LimitFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.EnumSupplier;
import lombok.NonNull;

public class DefaultSuggestions
implements CommandExtension {
    @Override
    public void register(@NonNull CommandProvider commandProvider) {
        if (commandProvider == null) {
            throw new NullPointerException("commandProvider is marked non-null but is null");
        }
        commandProvider.registerSuggestionFilter("limit", new LimitFilter());
        commandProvider.registerSuggestion("@enum", new EnumSupplier());
    }
}

