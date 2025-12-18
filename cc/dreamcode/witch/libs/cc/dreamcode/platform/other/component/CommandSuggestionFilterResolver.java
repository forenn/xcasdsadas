/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.SuggestionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.annotation.SuggestionKey;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.Map;
import lombok.NonNull;

public class CommandSuggestionFilterResolver
implements ComponentClassResolver<SuggestionFilter> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandSuggestionFilterResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<SuggestionFilter> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return SuggestionFilter.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "suggestion-filter";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull SuggestionFilter suggestionFilter) {
        if (suggestionFilter == null) {
            throw new NullPointerException("suggestionFilter is marked non-null but is null");
        }
        SuggestionKey suggestionKey = suggestionFilter.getClass().getAnnotation(SuggestionKey.class);
        if (suggestionKey == null) {
            throw new PlatformException("SuggestionFilter must have @SuggestionKey annotation.");
        }
        return MapBuilder.of("key", suggestionKey.value());
    }

    @Override
    public SuggestionFilter resolve(@NonNull Injector injector, @NonNull Class<SuggestionFilter> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        SuggestionFilter suggestionFilter = injector.createInstance(type);
        SuggestionKey suggestionKey = suggestionFilter.getClass().getAnnotation(SuggestionKey.class);
        if (suggestionKey == null) {
            throw new PlatformException("SuggestionFilter must have @SuggestionKey annotation.");
        }
        this.commandProvider.registerSuggestionFilter(suggestionKey.value(), suggestionFilter);
        return suggestionFilter;
    }
}

