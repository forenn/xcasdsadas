/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandContext;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandPathMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Args;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Async;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Permission;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Sender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidInputException;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.ResolverService;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.SuggestionService;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.Generated;
import lombok.NonNull;

public class CommandMeta {
    private final CommandContext commandContext;
    private final CommandBase commandBase;
    private final Object commandInstance;
    private final boolean async;
    private final String[] basePermissions;
    private final DreamSender.Type[] baseSenderTypes;
    private final List<CommandPathMeta> commandPaths;
    private final SuggestionService suggestionService;
    private final ResolverService resolverService;

    public CommandMeta(@NonNull SuggestionService suggestionService, @NonNull ResolverService resolverService, @NonNull CommandContext commandContext, @NonNull CommandBase commandBase, @NonNull Object commandInstance) {
        if (suggestionService == null) {
            throw new NullPointerException("suggestionService is marked non-null but is null");
        }
        if (resolverService == null) {
            throw new NullPointerException("resolverService is marked non-null but is null");
        }
        if (commandContext == null) {
            throw new NullPointerException("commandContext is marked non-null but is null");
        }
        if (commandBase == null) {
            throw new NullPointerException("commandBase is marked non-null but is null");
        }
        if (commandInstance == null) {
            throw new NullPointerException("commandInstance is marked non-null but is null");
        }
        this.suggestionService = suggestionService;
        this.resolverService = resolverService;
        this.commandContext = commandContext;
        this.commandBase = commandBase;
        this.commandInstance = commandInstance;
        this.async = commandBase.getClass().getAnnotation(Async.class) != null;
        Permission[] permissionsArray = (Permission[])commandBase.getClass().getAnnotationsByType(Permission.class);
        this.basePermissions = (String[])Arrays.stream(permissionsArray).map(Permission::value).toArray(String[]::new);
        Sender[] sendersArray = (Sender[])commandBase.getClass().getAnnotationsByType(Sender.class);
        this.baseSenderTypes = (DreamSender.Type[])Arrays.stream(sendersArray).map(Sender::value).toArray(DreamSender.Type[]::new);
        this.commandPaths = commandBase.getCommandPaths(this);
    }

    public List<CommandPathMeta> getFilteredCommandPaths(@NonNull DreamSender<?> sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        return this.commandPaths.stream().filter(commandPathMeta -> {
            List<DreamSender.Type> senderTypes = commandPathMeta.getSendersType();
            return senderTypes.isEmpty() || senderTypes.contains((Object)sender.getType());
        }).filter(commandPathMeta -> {
            for (String permission : commandPathMeta.getPermissions()) {
                if (sender.hasPermission(permission)) continue;
                return false;
            }
            return true;
        }).collect(Collectors.toList());
    }

    public List<String> getSuggestion(@NonNull DreamSender<?> sender, @NonNull CommandInput commandInput) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        ListBuilder<String> listBuilder = new ListBuilder<String>();
        for (CommandPathMeta commandPath : this.getFilteredCommandPaths(sender)) {
            listBuilder.addAll(commandPath.getSuggestion(this.suggestionService, commandInput));
        }
        return listBuilder.build().stream().distinct().collect(Collectors.toList());
    }

    public Stream<CommandPathMeta> findExecutor(@NonNull CommandInput commandInput, boolean throwInvalidInput) {
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        return this.commandPaths.stream().filter(commandPathMeta -> {
            int pathLength;
            int n = pathLength = commandPathMeta.getPath().isEmpty() ? 0 : commandPathMeta.getPath().split(" ").length;
            if (commandInput.getArguments().length < pathLength) {
                return false;
            }
            if (commandPathMeta.getParamMultiArgs().isEmpty() && commandInput.getArguments().length > pathLength + commandPathMeta.getParamArgs().size() + commandPathMeta.getParamOptionalArgs().size()) {
                return false;
            }
            String argumentEntry = StringUtil.join(commandInput.getArguments(), " ", 0, pathLength);
            return commandPathMeta.getPath().equalsIgnoreCase(argumentEntry);
        }).sorted((o1, o2) -> {
            int firstPathLength = o1.getPath().isEmpty() ? 0 : o1.getPath().split(" ").length + 1;
            int secondPathLength = o2.getPath().isEmpty() ? 0 : o2.getPath().split(" ").length + 1;
            return Integer.compare(secondPathLength + o2.getParamArgs().size(), firstPathLength + o1.getParamArgs().size());
        }).filter(commandPathMeta -> {
            int pathLength = commandPathMeta.getPath().isEmpty() ? 0 : commandPathMeta.getPath().split(" ").length;
            String[] params = new String[commandInput.getArguments().length - pathLength];
            System.arraycopy(commandInput.getArguments(), pathLength, params, 0, params.length);
            if (params.length < commandPathMeta.getParamArgs().size()) {
                return false;
            }
            ArrayList argClasses = new ArrayList(commandPathMeta.getParamArgs().values());
            for (int index = 0; index < commandPathMeta.getParamArgs().size(); ++index) {
                String input = params[index];
                Class paramType = (Class)argClasses.get(index);
                if (this.resolverService.support(paramType, input)) continue;
                if (throwInvalidInput) {
                    throw new InvalidInputException(paramType, input, "Cannot resolve param " + input + " as a " + paramType.getSimpleName());
                }
                return false;
            }
            if (commandPathMeta.getParamMultiArgs().isEmpty()) {
                return true;
            }
            for (Map.Entry<Integer, Class<?>> entry : commandPathMeta.getParamMultiArgs().entrySet()) {
                int index = entry.getKey();
                Class<?> paramType = entry.getValue().getComponentType();
                Optional<Annotation> optionalAnnotation = Arrays.stream(commandPathMeta.getParamAnnotations().get(index)).filter(annotation -> annotation.annotationType().equals(Args.class)).findAny();
                if (!optionalAnnotation.isPresent()) {
                    throw new RuntimeException("Annotation @Args not found (critical bug)");
                }
                Args args = (Args)optionalAnnotation.get();
                String skip = StringUtil.join(params, " ", args.min() == -1 ? 0 : Math.min(args.min(), params.length), args.max() == -1 ? params.length : Math.min(args.max(), params.length));
                for (String restParam : skip.split(" ")) {
                    if (this.resolverService.support(paramType, restParam)) continue;
                    if (throwInvalidInput) {
                        throw new InvalidInputException(paramType, restParam, "Cannot resolve param " + restParam + " as a " + paramType.getSimpleName());
                    }
                    return false;
                }
            }
            return true;
        });
    }

    @Generated
    public CommandContext getCommandContext() {
        return this.commandContext;
    }

    @Generated
    public CommandBase getCommandBase() {
        return this.commandBase;
    }

    @Generated
    public Object getCommandInstance() {
        return this.commandInstance;
    }

    @Generated
    public boolean isAsync() {
        return this.async;
    }

    @Generated
    public String[] getBasePermissions() {
        return this.basePermissions;
    }

    @Generated
    public DreamSender.Type[] getBaseSenderTypes() {
        return this.baseSenderTypes;
    }

    @Generated
    public List<CommandPathMeta> getCommandPaths() {
        return this.commandPaths;
    }

    @Generated
    public SuggestionService getSuggestionService() {
        return this.suggestionService;
    }

    @Generated
    public ResolverService getResolverService() {
        return this.resolverService;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandMeta)) {
            return false;
        }
        CommandMeta other = (CommandMeta)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isAsync() != other.isAsync()) {
            return false;
        }
        CommandContext this$commandContext = this.getCommandContext();
        CommandContext other$commandContext = other.getCommandContext();
        if (this$commandContext == null ? other$commandContext != null : !((Object)this$commandContext).equals(other$commandContext)) {
            return false;
        }
        CommandBase this$commandBase = this.getCommandBase();
        CommandBase other$commandBase = other.getCommandBase();
        if (this$commandBase == null ? other$commandBase != null : !this$commandBase.equals(other$commandBase)) {
            return false;
        }
        Object this$commandInstance = this.getCommandInstance();
        Object other$commandInstance = other.getCommandInstance();
        if (this$commandInstance == null ? other$commandInstance != null : !this$commandInstance.equals(other$commandInstance)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getBasePermissions(), other.getBasePermissions())) {
            return false;
        }
        if (!Arrays.deepEquals((Object[])this.getBaseSenderTypes(), (Object[])other.getBaseSenderTypes())) {
            return false;
        }
        List<CommandPathMeta> this$commandPaths = this.getCommandPaths();
        List<CommandPathMeta> other$commandPaths = other.getCommandPaths();
        if (this$commandPaths == null ? other$commandPaths != null : !((Object)this$commandPaths).equals(other$commandPaths)) {
            return false;
        }
        SuggestionService this$suggestionService = this.getSuggestionService();
        SuggestionService other$suggestionService = other.getSuggestionService();
        if (this$suggestionService == null ? other$suggestionService != null : !this$suggestionService.equals(other$suggestionService)) {
            return false;
        }
        ResolverService this$resolverService = this.getResolverService();
        ResolverService other$resolverService = other.getResolverService();
        return !(this$resolverService == null ? other$resolverService != null : !this$resolverService.equals(other$resolverService));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CommandMeta;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isAsync() ? 79 : 97);
        CommandContext $commandContext = this.getCommandContext();
        result = result * 59 + ($commandContext == null ? 43 : ((Object)$commandContext).hashCode());
        CommandBase $commandBase = this.getCommandBase();
        result = result * 59 + ($commandBase == null ? 43 : $commandBase.hashCode());
        Object $commandInstance = this.getCommandInstance();
        result = result * 59 + ($commandInstance == null ? 43 : $commandInstance.hashCode());
        result = result * 59 + Arrays.deepHashCode(this.getBasePermissions());
        result = result * 59 + Arrays.deepHashCode((Object[])this.getBaseSenderTypes());
        List<CommandPathMeta> $commandPaths = this.getCommandPaths();
        result = result * 59 + ($commandPaths == null ? 43 : ((Object)$commandPaths).hashCode());
        SuggestionService $suggestionService = this.getSuggestionService();
        result = result * 59 + ($suggestionService == null ? 43 : $suggestionService.hashCode());
        ResolverService $resolverService = this.getResolverService();
        result = result * 59 + ($resolverService == null ? 43 : $resolverService.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CommandMeta(commandContext=" + this.getCommandContext() + ", commandBase=" + this.getCommandBase() + ", commandInstance=" + this.getCommandInstance() + ", async=" + this.isAsync() + ", basePermissions=" + Arrays.deepToString(this.getBasePermissions()) + ", baseSenderTypes=" + Arrays.deepToString((Object[])this.getBaseSenderTypes()) + ", commandPaths=" + this.getCommandPaths() + ", suggestionService=" + this.getSuggestionService() + ", resolverService=" + this.getResolverService() + ")";
    }
}

