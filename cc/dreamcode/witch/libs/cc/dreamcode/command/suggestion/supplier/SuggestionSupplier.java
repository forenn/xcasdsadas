/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier;

import java.util.List;
import lombok.NonNull;

public interface SuggestionSupplier {
    public List<String> supply(@NonNull Class<?> var1);
}

