/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentService;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.ArrayTransformerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandBaseResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandBindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandExtensionResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandResultResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandSuggestionFilterResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.CommandSuggestionResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.InvalidInputHandlerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.InvalidPermissionHandlerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.InvalidSenderHandlerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.InvalidUsageHandlerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.ObjectTransformerResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.method.CommandMethodResolver;
import lombok.NonNull;

public class DreamCommandExtension
implements ComponentExtension {
    @Override
    public void register(@NonNull ComponentService componentService) {
        if (componentService == null) {
            throw new NullPointerException("componentService is marked non-null but is null");
        }
        componentService.registerResolver(CommandBaseResolver.class);
        componentService.registerResolver(CommandExtensionResolver.class);
        componentService.registerResolver(InvalidInputHandlerResolver.class);
        componentService.registerResolver(InvalidPermissionHandlerResolver.class);
        componentService.registerResolver(InvalidSenderHandlerResolver.class);
        componentService.registerResolver(InvalidUsageHandlerResolver.class);
        componentService.registerResolver(ObjectTransformerResolver.class);
        componentService.registerResolver(ArrayTransformerResolver.class);
        componentService.registerResolver(CommandBindResolver.class);
        componentService.registerResolver(CommandResultResolver.class);
        componentService.registerResolver(CommandSuggestionResolver.class);
        componentService.registerResolver(CommandSuggestionFilterResolver.class);
        componentService.registerMethodResolver(CommandMethodResolver.class);
    }
}

