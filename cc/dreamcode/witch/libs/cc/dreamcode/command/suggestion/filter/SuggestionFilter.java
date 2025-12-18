/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter;

import java.util.List;
import lombok.NonNull;

public interface SuggestionFilter {
    public List<String> filter(@NonNull List<String> var1, @NonNull String var2);
}

