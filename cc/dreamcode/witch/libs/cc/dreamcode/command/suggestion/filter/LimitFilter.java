/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter;

import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidInputException;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.SuggestionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.ParseUtil;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.NonNull;

public class LimitFilter
implements SuggestionFilter {
    @Override
    public List<String> filter(@NonNull List<String> suggestions, @NonNull String data) {
        if (suggestions == null) {
            throw new NullPointerException("suggestions is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        Optional<Integer> optionalInteger = ParseUtil.parseInteger(data);
        if (!optionalInteger.isPresent()) {
            throw new InvalidInputException(Integer.class, data, "Limit value is not Integer");
        }
        int limit = optionalInteger.get();
        return suggestions.stream().limit(limit).collect(Collectors.toList());
    }
}

