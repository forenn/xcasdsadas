/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion;

import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.SuggestionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import lombok.NonNull;

public class SuggestionCache {
    private final Map<String, SuggestionSupplier> suggestionMap = new HashMap<String, SuggestionSupplier>();
    private final Map<String, SuggestionFilter> suggestionFilterMap = new HashMap<String, SuggestionFilter>();

    public Optional<SuggestionSupplier> getSuggestion(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return Optional.ofNullable(this.suggestionMap.get(key));
    }

    public Optional<SuggestionFilter> getSuggestionFilter(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return Optional.ofNullable(this.suggestionFilterMap.get(key));
    }

    public void addSuggestion(@NonNull String key, @NonNull SuggestionSupplier supplier) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        this.suggestionMap.put(key, supplier);
    }

    public void addSuggestionFilter(@NonNull String key, @NonNull SuggestionFilter suggestionFilter) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (suggestionFilter == null) {
            throw new NullPointerException("suggestionFilter is marked non-null but is null");
        }
        this.suggestionFilterMap.put(key, suggestionFilter);
    }

    public void removeSuggestion(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (!this.suggestionMap.containsKey(key)) {
            return;
        }
        this.suggestionMap.remove(key);
    }

    public void removeSuggestionFilter(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        if (!this.suggestionFilterMap.containsKey(key)) {
            return;
        }
        this.suggestionFilterMap.remove(key);
    }
}

