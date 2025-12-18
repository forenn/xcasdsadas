/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.result;

import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultCache;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultResolver;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;

public class ResultService {
    private final ResultCache resultCache;

    public void resolveResult(@NonNull DreamSender<?> sender, @NonNull Class<?> type, @NonNull Object object) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        Optional<ResultResolver> optionalResultResolver = this.resultCache.get(type);
        if (!optionalResultResolver.isPresent()) {
            throw new RuntimeException("Cannot resolve method result, missing resolver: " + type);
        }
        ResultResolver resultResolver = optionalResultResolver.get();
        resultResolver.resolveResult(sender, type, object);
    }

    @Generated
    public ResultService(ResultCache resultCache) {
        this.resultCache = resultCache;
    }
}

