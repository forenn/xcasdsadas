/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class CommandResultResolver
implements ComponentClassResolver<ResultResolver> {
    private final CommandProvider commandProvider;

    @Inject
    public CommandResultResolver(CommandProvider commandProvider) {
        this.commandProvider = commandProvider;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<ResultResolver> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ResultResolver.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "cmd-result-resolver";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull ResultResolver resultResolver) {
        if (resultResolver == null) {
            throw new NullPointerException("resultResolver is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    @Override
    public ResultResolver resolve(@NonNull Injector injector, @NonNull Class<ResultResolver> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        ResultResolver resultResolver = injector.createInstance(type);
        this.commandProvider.registerResult(resultResolver);
        return resultResolver;
    }
}

