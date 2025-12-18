/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion;

import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Completion;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.CompletionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.SuggestionCache;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.SuggestionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import lombok.Generated;
import lombok.NonNull;

public class SuggestionService {
    private final SuggestionCache suggestionCache;

    public List<String> getSuggestion(@NonNull Class<?> paramType, @NonNull Completion completion) {
        if (paramType == null) {
            throw new NullPointerException("paramType is marked non-null but is null");
        }
        if (completion == null) {
            throw new NullPointerException("completion is marked non-null but is null");
        }
        ArrayList<String> suggestions = new ArrayList<String>();
        for (String value : completion.value()) {
            CompletionFilter[] completionFilterArray;
            String[] split = value.split(" ");
            if (split.length == 0) continue;
            String firstValue = split[0];
            Optional<SuggestionSupplier> optionalSupplier = this.suggestionCache.getSuggestion(firstValue);
            if (!optionalSupplier.isPresent()) {
                suggestions.add(firstValue);
                continue;
            }
            SuggestionSupplier supplier = optionalSupplier.get();
            AtomicReference<List<String>> reference = new AtomicReference<List<String>>(supplier.supply(paramType));
            for (CompletionFilter completionFilter : completionFilterArray = completion.filter()) {
                Optional<SuggestionFilter> optionalFilter = this.suggestionCache.getSuggestionFilter(completionFilter.name());
                if (!optionalFilter.isPresent()) {
                    throw new RuntimeException("Cannot resolve suggestion-filter by key: " + completionFilter.name());
                }
                SuggestionFilter suggestionFilter = optionalFilter.get();
                reference.set(suggestionFilter.filter(reference.get(), completionFilter.value()));
            }
            suggestions.addAll((Collection<String>)reference.get());
        }
        return suggestions;
    }

    @Generated
    public SuggestionService(SuggestionCache suggestionCache) {
        this.suggestionCache = suggestionCache;
    }
}

