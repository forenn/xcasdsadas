/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.annotation.SuggestionKey;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.Map;
import lombok.NonNull;

public class CommandSuggestionResolver
implements ComponentClassResolver<SuggestionSupplier> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandSuggestionResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<SuggestionSupplier> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return SuggestionSupplier.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "suggestion-supplier";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull SuggestionSupplier suggestionSupplier) {
        if (suggestionSupplier == null) {
            throw new NullPointerException("suggestionSupplier is marked non-null but is null");
        }
        SuggestionKey suggestionKey = suggestionSupplier.getClass().getAnnotation(SuggestionKey.class);
        if (suggestionKey == null) {
            throw new PlatformException("SuggestionSupplier must have @SuggestionKey annotation.");
        }
        return MapBuilder.of("key", suggestionKey.value());
    }

    @Override
    public SuggestionSupplier resolve(@NonNull Injector injector, @NonNull Class<SuggestionSupplier> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        SuggestionSupplier suggestionSupplier = injector.createInstance(type);
        SuggestionKey suggestionKey = suggestionSupplier.getClass().getAnnotation(SuggestionKey.class);
        if (suggestionKey == null) {
            throw new PlatformException("SuggestionSupplier must have @SuggestionKey annotation.");
        }
        this.commandProvider.registerSuggestion(suggestionKey.value(), suggestionSupplier);
        return suggestionSupplier;
    }
}

