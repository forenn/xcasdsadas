/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandProviderImpl;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandRegistry;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandScheduler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidInputHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidPermissionHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidSenderHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidUsageHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.filter.SuggestionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.supplier.SuggestionSupplier;
import java.util.List;
import lombok.NonNull;

public interface CommandProvider {
    public List<String> getSuggestion(@NonNull DreamSender<?> var1, @NonNull String var2);

    public List<String> getSuggestion(@NonNull DreamSender<?> var1, @NonNull CommandInput var2);

    public CommandProviderImpl call(@NonNull DreamSender<?> var1, @NonNull String var2);

    public CommandProviderImpl call(@NonNull DreamSender<?> var1, @NonNull CommandInput var2);

    public CommandProviderImpl register(@NonNull CommandBase var1);

    public CommandProviderImpl register(@NonNull CommandContext var1, @NonNull CommandBase var2);

    public CommandProviderImpl register(@NonNull CommandContext var1, @NonNull CommandBase var2, @NonNull Object var3);

    public CommandProviderImpl unregister(@NonNull CommandContext var1);

    public CommandProviderImpl registerExtension(@NonNull CommandExtension var1);

    public CommandProviderImpl registerTransformer(@NonNull ObjectTransformer<?> var1);

    public CommandProviderImpl registerTransformer(@NonNull ArrayTransformer<?> var1);

    public CommandProviderImpl unregisterTransformer(@NonNull Class<?> var1, boolean var2);

    public CommandProviderImpl registerBind(@NonNull BindResolver<?> var1);

    public CommandProviderImpl unregisterBind(@NonNull Class<?> var1);

    public CommandProviderImpl registerResult(@NonNull ResultResolver var1);

    public CommandProviderImpl unregisterResult(@NonNull Class<?> var1);

    public CommandProviderImpl registerSuggestion(@NonNull String var1, @NonNull SuggestionSupplier var2);

    public CommandProviderImpl unregisterSuggestion(@NonNull String var1);

    public CommandProviderImpl registerSuggestionFilter(@NonNull String var1, @NonNull SuggestionFilter var2);

    public CommandProviderImpl unregisterSuggestionFilter(@NonNull String var1);

    public InvalidPermissionHandler getInvalidPermissionHandler();

    public CommandProviderImpl setInvalidPermissionHandler(@NonNull InvalidPermissionHandler var1);

    public InvalidSenderHandler getInvalidSenderHandler();

    public CommandProviderImpl setInvalidSenderHandler(@NonNull InvalidSenderHandler var1);

    public InvalidUsageHandler getInvalidUsageHandler();

    public CommandProviderImpl setInvalidUsageHandler(@NonNull InvalidUsageHandler var1);

    public InvalidInputHandler getInvalidInputHandler();

    public CommandProviderImpl setInvalidInputHandler(@NonNull InvalidInputHandler var1);

    public CommandRegistry getCommandRegistry();

    public CommandProviderImpl setCommandRegistry(@NonNull CommandRegistry var1);

    public CommandProviderImpl registerAssignableClass(@NonNull Class<?> var1, @NonNull Class<?> var2);

    public CommandProviderImpl unregisterAssignableClass(@NonNull Class<?> var1, @NonNull Class<?> var2);

    public CommandScheduler getCommandScheduler();

    public CommandProviderImpl setCommandScheduler(@NonNull CommandScheduler var1);
}

