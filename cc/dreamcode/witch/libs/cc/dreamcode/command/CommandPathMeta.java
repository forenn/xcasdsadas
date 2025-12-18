/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandArgument;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandExecutor;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Arg;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Args;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Async;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Completion;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.OptArg;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Permission;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Sender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.suggestion.SuggestionService;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.object.Duo;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.option.Option;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Generated;
import lombok.NonNull;

public class CommandPathMeta {
    private final CommandMeta commandMeta;
    private final Method method;
    private final Map<Integer, Annotation[]> argAnnotations;
    private final Map<Integer, Class<?>> argClasses;
    private final Map<Integer, CommandArgument> argNames;
    private final Map<Integer, CommandArgument> argDisplayNames;
    private final Map<Integer, Annotation[]> paramAnnotations;
    private final Map<Integer, Class<?>> paramArgs;
    private final Map<Integer, Class<?>> paramMultiArgs;
    private final Map<Integer, Duo<Class<?>, Boolean>> paramOptionalArgs;
    private final Map<Integer, Class<?>> paramBinds;
    private final String path;
    private final String description;
    private final boolean async;
    private final String[] pathPermissions;
    private final DreamSender.Type[] pathSenderTypes;
    private final CommandExecutor commandExecutor;

    public CommandPathMeta(@NonNull CommandMeta commandMeta, @NonNull Method method, @NonNull Executor executor) {
        Parameter parameter;
        int index;
        if (commandMeta == null) {
            throw new NullPointerException("commandMeta is marked non-null but is null");
        }
        if (method == null) {
            throw new NullPointerException("method is marked non-null but is null");
        }
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        this.commandMeta = commandMeta;
        this.method = method;
        this.paramAnnotations = new HashMap<Integer, Annotation[]>();
        for (int index2 = 0; index2 < this.method.getParameterAnnotations().length; ++index2) {
            this.paramAnnotations.put(index2, this.method.getParameterAnnotations()[index2]);
        }
        this.argAnnotations = new HashMap<Integer, Annotation[]>();
        this.argClasses = new HashMap();
        this.argNames = new HashMap<Integer, CommandArgument>();
        this.argDisplayNames = new HashMap<Integer, CommandArgument>();
        AtomicInteger atomicNameIndex = new AtomicInteger();
        for (index = 0; index < this.method.getParameters().length; ++index) {
            Type paramType;
            ParameterizedType parameterizedType;
            this.argAnnotations.put(atomicNameIndex.get(), this.paramAnnotations.get(index));
            parameter = this.method.getParameters()[index];
            Optional<Annotation> optionalArg = Arrays.stream(this.paramAnnotations.get(index)).filter(annotation -> Arg.class.isAssignableFrom(annotation.annotationType())).findAny();
            if (optionalArg.isPresent()) {
                Arg arg = (Arg)optionalArg.get();
                String name = Objects.equals(arg.value(), "") ? parameter.getName() : arg.value();
                this.argClasses.put(atomicNameIndex.get(), parameter.getType());
                this.argNames.put(atomicNameIndex.get(), new CommandArgument(CommandArgument.Type.ARG, name));
                this.argDisplayNames.put(atomicNameIndex.getAndIncrement(), new CommandArgument(CommandArgument.Type.ARG, "<" + name + ">"));
                continue;
            }
            Optional<Annotation> optionalArgs = Arrays.stream(this.paramAnnotations.get(index)).filter(annotation -> Args.class.isAssignableFrom(annotation.annotationType())).findAny();
            if (optionalArgs.isPresent()) {
                Args args = (Args)optionalArgs.get();
                String name = Objects.equals(args.value(), "") ? parameter.getName() : args.value();
                this.argClasses.put(atomicNameIndex.get(), parameter.getType());
                this.argNames.put(atomicNameIndex.get(), new CommandArgument(CommandArgument.Type.ARGS, name));
                this.argDisplayNames.put(atomicNameIndex.getAndIncrement(), new CommandArgument(CommandArgument.Type.ARGS, "(" + name + ")"));
                continue;
            }
            Optional<Annotation> optionalOptArg = Arrays.stream(this.paramAnnotations.get(index)).filter(annotation -> OptArg.class.isAssignableFrom(annotation.annotationType())).findAny();
            if (!optionalOptArg.isPresent()) continue;
            OptArg optArg = (OptArg)optionalOptArg.get();
            String name = Objects.equals(optArg.value(), "") ? parameter.getName() : optArg.value();
            Class rawType = parameter.getType();
            if ((Optional.class.isAssignableFrom(rawType) || Option.class.isAssignableFrom(rawType)) && (parameterizedType = (ParameterizedType)parameter.getParameterizedType()).getActualTypeArguments().length == 1 && (paramType = parameterizedType.getActualTypeArguments()[0]) instanceof Class) {
                rawType = (Class)paramType;
            }
            this.argClasses.put(atomicNameIndex.get(), rawType);
            this.argNames.put(atomicNameIndex.get(), new CommandArgument(CommandArgument.Type.OPTIONAL_ARG, name));
            this.argDisplayNames.put(atomicNameIndex.getAndIncrement(), new CommandArgument(CommandArgument.Type.OPTIONAL_ARG, "[" + name + "]"));
        }
        this.paramArgs = new HashMap();
        this.paramMultiArgs = new HashMap();
        this.paramOptionalArgs = new HashMap();
        this.paramBinds = new HashMap();
        for (index = 0; index < this.method.getParameters().length; ++index) {
            parameter = this.method.getParameters()[index];
            if (Arrays.stream(this.paramAnnotations.get(index)).anyMatch(annotation -> Arg.class.isAssignableFrom(annotation.annotationType()))) {
                int finalIndex = index;
                if (this.paramOptionalArgs.keySet().stream().anyMatch(argIndex -> argIndex < finalIndex)) {
                    throw new RuntimeException("@OptionalArg must be specified after @Arg params");
                }
                this.paramArgs.put(index, parameter.getType());
                continue;
            }
            if (Arrays.stream(this.paramAnnotations.get(index)).anyMatch(annotation -> Args.class.isAssignableFrom(annotation.annotationType()))) {
                this.paramMultiArgs.put(index, parameter.getType());
                continue;
            }
            if (Arrays.stream(this.paramAnnotations.get(index)).anyMatch(annotation -> OptArg.class.isAssignableFrom(annotation.annotationType()))) {
                Type paramType;
                Class<?> rawOptionalType = parameter.getType();
                if (!Optional.class.isAssignableFrom(rawOptionalType) && !Option.class.isAssignableFrom(rawOptionalType)) {
                    this.paramOptionalArgs.put(index, Duo.of(rawOptionalType, false));
                    continue;
                }
                ParameterizedType parameterizedType = (ParameterizedType)parameter.getParameterizedType();
                if (parameterizedType.getActualTypeArguments().length == 1 && (paramType = parameterizedType.getActualTypeArguments()[0]) instanceof Class) {
                    this.paramOptionalArgs.put(index, Duo.of((Class)paramType, true));
                    continue;
                }
                throw new RuntimeException("Cannot resolve optional value by index " + index);
            }
            this.paramBinds.put(index, parameter.getType());
        }
        this.path = executor.path();
        this.description = executor.description();
        this.async = this.method.getAnnotation(Async.class) != null;
        Permission[] permissionsArray = (Permission[])this.method.getAnnotationsByType(Permission.class);
        this.pathPermissions = (String[])Arrays.stream(permissionsArray).map(Permission::value).toArray(String[]::new);
        Sender[] sendersArray = (Sender[])this.method.getAnnotationsByType(Sender.class);
        this.pathSenderTypes = (DreamSender.Type[])Arrays.stream(sendersArray).map(Sender::value).toArray(DreamSender.Type[]::new);
        this.commandExecutor = new CommandExecutor(commandMeta, this);
    }

    public boolean isAsync() {
        if (this.commandMeta.isAsync()) {
            return true;
        }
        return this.async;
    }

    public List<String> getPermissions() {
        ArrayList<String> permissions = new ArrayList<String>();
        Collections.addAll(permissions, this.commandMeta.getBasePermissions());
        Collections.addAll(permissions, this.pathPermissions);
        return permissions;
    }

    public List<DreamSender.Type> getSendersType() {
        ArrayList<DreamSender.Type> senderTypes = new ArrayList<DreamSender.Type>();
        Collections.addAll(senderTypes, this.commandMeta.getBaseSenderTypes());
        Collections.addAll(senderTypes, this.pathSenderTypes);
        return senderTypes;
    }

    public String getUsage() {
        ArrayList<String> listBuilder = new ArrayList<String>();
        listBuilder.add("/" + this.commandMeta.getCommandContext().getName());
        if (!this.path.isEmpty()) {
            listBuilder.addAll(Arrays.asList(this.path.split(" ")));
        }
        this.argDisplayNames.values().stream().map(CommandArgument::getValue).forEach(listBuilder::add);
        return StringUtil.join(listBuilder, " ");
    }

    public List<String> getSuggestion(@NonNull SuggestionService suggestionService, @NonNull CommandInput commandInput) {
        String lastWord;
        int argumentLength;
        if (suggestionService == null) {
            throw new NullPointerException("suggestionService is marked non-null but is null");
        }
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        ListBuilder<String> listBuilder = new ListBuilder<String>();
        String[] splitPath = this.path.split(" ");
        int splitPathLength = this.path.isEmpty() ? 0 : splitPath.length;
        String[] arguments = commandInput.getArguments();
        String joinArguments = StringUtil.join(arguments, " ");
        if (arguments.length > splitPathLength && !joinArguments.startsWith(this.path)) {
            return listBuilder.build();
        }
        if (arguments.length <= splitPathLength && !this.path.startsWith(joinArguments)) {
            return listBuilder.build();
        }
        int n = arguments.length - 1 == -1 ? (commandInput.isSpaceAtTheEnd() ? 0 : -1) : (argumentLength = commandInput.isSpaceAtTheEnd() ? arguments.length : arguments.length - 1);
        if (argumentLength == -1) {
            return listBuilder.build();
        }
        int argumentParamLength = argumentLength - splitPathLength;
        if (argumentParamLength < 0) {
            listBuilder.add(splitPath[argumentLength]);
            return listBuilder.build();
        }
        this.paramMultiArgs.forEach((index, classType) -> {
            int max;
            Optional<Annotation> optionalAnnotation = Arrays.stream(this.paramAnnotations.get(index)).filter(annotation -> annotation.annotationType().equals(Args.class)).findAny();
            if (!optionalAnnotation.isPresent()) {
                throw new RuntimeException("Annotation @Args not found (critical bug)");
            }
            Args args = (Args)optionalAnnotation.get();
            int min = args.min() == -1 ? 0 : args.min();
            int n = max = args.max() == -1 ? argumentParamLength : args.max();
            if (argumentParamLength >= min && argumentParamLength <= max) {
                String displayName = this.argDisplayNames.get(index - this.paramBinds.size()).getValue();
                listBuilder.add(displayName);
            }
        });
        String string = commandInput.isSpaceAtTheEnd() ? "" : (lastWord = arguments.length == 0 ? "" : arguments[arguments.length - 1]);
        if (!this.argNames.containsKey(argumentParamLength)) {
            return listBuilder.build();
        }
        CommandArgument commandArgument = this.argNames.get(argumentParamLength);
        Optional<Completion> optionalCompletion = Arrays.stream((Completion[])this.method.getAnnotationsByType(Completion.class)).filter(completion -> Objects.equals(completion.arg(), commandArgument.getValue())).findAny();
        if (!optionalCompletion.isPresent()) {
            CommandArgument commandDisplayArgument = this.argDisplayNames.get(argumentParamLength);
            if (!commandDisplayArgument.getType().equals((Object)CommandArgument.Type.ARGS)) {
                listBuilder.add(commandDisplayArgument.getValue());
            }
            return listBuilder.build();
        }
        Completion completion2 = optionalCompletion.get();
        Class<?> suggestionParamType = this.argClasses.get(argumentParamLength);
        suggestionService.getSuggestion(suggestionParamType, completion2).stream().filter(text -> text.startsWith("[") || text.startsWith("(") || text.startsWith("<") || text.startsWith(lastWord)).forEach(listBuilder::add);
        return listBuilder.build();
    }

    @Generated
    public CommandMeta getCommandMeta() {
        return this.commandMeta;
    }

    @Generated
    public Method getMethod() {
        return this.method;
    }

    @Generated
    public Map<Integer, Annotation[]> getArgAnnotations() {
        return this.argAnnotations;
    }

    @Generated
    public Map<Integer, Class<?>> getArgClasses() {
        return this.argClasses;
    }

    @Generated
    public Map<Integer, CommandArgument> getArgNames() {
        return this.argNames;
    }

    @Generated
    public Map<Integer, CommandArgument> getArgDisplayNames() {
        return this.argDisplayNames;
    }

    @Generated
    public Map<Integer, Annotation[]> getParamAnnotations() {
        return this.paramAnnotations;
    }

    @Generated
    public Map<Integer, Class<?>> getParamArgs() {
        return this.paramArgs;
    }

    @Generated
    public Map<Integer, Class<?>> getParamMultiArgs() {
        return this.paramMultiArgs;
    }

    @Generated
    public Map<Integer, Duo<Class<?>, Boolean>> getParamOptionalArgs() {
        return this.paramOptionalArgs;
    }

    @Generated
    public Map<Integer, Class<?>> getParamBinds() {
        return this.paramBinds;
    }

    @Generated
    public String getPath() {
        return this.path;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public String[] getPathPermissions() {
        return this.pathPermissions;
    }

    @Generated
    public DreamSender.Type[] getPathSenderTypes() {
        return this.pathSenderTypes;
    }

    @Generated
    public CommandExecutor getCommandExecutor() {
        return this.commandExecutor;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandPathMeta)) {
            return false;
        }
        CommandPathMeta other = (CommandPathMeta)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isAsync() != other.isAsync()) {
            return false;
        }
        CommandMeta this$commandMeta = this.getCommandMeta();
        CommandMeta other$commandMeta = other.getCommandMeta();
        if (this$commandMeta == null ? other$commandMeta != null : !((Object)this$commandMeta).equals(other$commandMeta)) {
            return false;
        }
        Method this$method = this.getMethod();
        Method other$method = other.getMethod();
        if (this$method == null ? other$method != null : !((Object)this$method).equals(other$method)) {
            return false;
        }
        Map<Integer, Annotation[]> this$argAnnotations = this.getArgAnnotations();
        Map<Integer, Annotation[]> other$argAnnotations = other.getArgAnnotations();
        if (this$argAnnotations == null ? other$argAnnotations != null : !((Object)this$argAnnotations).equals(other$argAnnotations)) {
            return false;
        }
        Map<Integer, Class<?>> this$argClasses = this.getArgClasses();
        Map<Integer, Class<?>> other$argClasses = other.getArgClasses();
        if (this$argClasses == null ? other$argClasses != null : !((Object)this$argClasses).equals(other$argClasses)) {
            return false;
        }
        Map<Integer, CommandArgument> this$argNames = this.getArgNames();
        Map<Integer, CommandArgument> other$argNames = other.getArgNames();
        if (this$argNames == null ? other$argNames != null : !((Object)this$argNames).equals(other$argNames)) {
            return false;
        }
        Map<Integer, CommandArgument> this$argDisplayNames = this.getArgDisplayNames();
        Map<Integer, CommandArgument> other$argDisplayNames = other.getArgDisplayNames();
        if (this$argDisplayNames == null ? other$argDisplayNames != null : !((Object)this$argDisplayNames).equals(other$argDisplayNames)) {
            return false;
        }
        Map<Integer, Annotation[]> this$paramAnnotations = this.getParamAnnotations();
        Map<Integer, Annotation[]> other$paramAnnotations = other.getParamAnnotations();
        if (this$paramAnnotations == null ? other$paramAnnotations != null : !((Object)this$paramAnnotations).equals(other$paramAnnotations)) {
            return false;
        }
        Map<Integer, Class<?>> this$paramArgs = this.getParamArgs();
        Map<Integer, Class<?>> other$paramArgs = other.getParamArgs();
        if (this$paramArgs == null ? other$paramArgs != null : !((Object)this$paramArgs).equals(other$paramArgs)) {
            return false;
        }
        Map<Integer, Class<?>> this$paramMultiArgs = this.getParamMultiArgs();
        Map<Integer, Class<?>> other$paramMultiArgs = other.getParamMultiArgs();
        if (this$paramMultiArgs == null ? other$paramMultiArgs != null : !((Object)this$paramMultiArgs).equals(other$paramMultiArgs)) {
            return false;
        }
        Map<Integer, Duo<Class<?>, Boolean>> this$paramOptionalArgs = this.getParamOptionalArgs();
        Map<Integer, Duo<Class<?>, Boolean>> other$paramOptionalArgs = other.getParamOptionalArgs();
        if (this$paramOptionalArgs == null ? other$paramOptionalArgs != null : !((Object)this$paramOptionalArgs).equals(other$paramOptionalArgs)) {
            return false;
        }
        Map<Integer, Class<?>> this$paramBinds = this.getParamBinds();
        Map<Integer, Class<?>> other$paramBinds = other.getParamBinds();
        if (this$paramBinds == null ? other$paramBinds != null : !((Object)this$paramBinds).equals(other$paramBinds)) {
            return false;
        }
        String this$path = this.getPath();
        String other$path = other.getPath();
        if (this$path == null ? other$path != null : !this$path.equals(other$path)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getPathPermissions(), other.getPathPermissions())) {
            return false;
        }
        if (!Arrays.deepEquals((Object[])this.getPathSenderTypes(), (Object[])other.getPathSenderTypes())) {
            return false;
        }
        CommandExecutor this$commandExecutor = this.getCommandExecutor();
        CommandExecutor other$commandExecutor = other.getCommandExecutor();
        return !(this$commandExecutor == null ? other$commandExecutor != null : !((Object)this$commandExecutor).equals(other$commandExecutor));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CommandPathMeta;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isAsync() ? 79 : 97);
        CommandMeta $commandMeta = this.getCommandMeta();
        result = result * 59 + ($commandMeta == null ? 43 : ((Object)$commandMeta).hashCode());
        Method $method = this.getMethod();
        result = result * 59 + ($method == null ? 43 : ((Object)$method).hashCode());
        Map<Integer, Annotation[]> $argAnnotations = this.getArgAnnotations();
        result = result * 59 + ($argAnnotations == null ? 43 : ((Object)$argAnnotations).hashCode());
        Map<Integer, Class<?>> $argClasses = this.getArgClasses();
        result = result * 59 + ($argClasses == null ? 43 : ((Object)$argClasses).hashCode());
        Map<Integer, CommandArgument> $argNames = this.getArgNames();
        result = result * 59 + ($argNames == null ? 43 : ((Object)$argNames).hashCode());
        Map<Integer, CommandArgument> $argDisplayNames = this.getArgDisplayNames();
        result = result * 59 + ($argDisplayNames == null ? 43 : ((Object)$argDisplayNames).hashCode());
        Map<Integer, Annotation[]> $paramAnnotations = this.getParamAnnotations();
        result = result * 59 + ($paramAnnotations == null ? 43 : ((Object)$paramAnnotations).hashCode());
        Map<Integer, Class<?>> $paramArgs = this.getParamArgs();
        result = result * 59 + ($paramArgs == null ? 43 : ((Object)$paramArgs).hashCode());
        Map<Integer, Class<?>> $paramMultiArgs = this.getParamMultiArgs();
        result = result * 59 + ($paramMultiArgs == null ? 43 : ((Object)$paramMultiArgs).hashCode());
        Map<Integer, Duo<Class<?>, Boolean>> $paramOptionalArgs = this.getParamOptionalArgs();
        result = result * 59 + ($paramOptionalArgs == null ? 43 : ((Object)$paramOptionalArgs).hashCode());
        Map<Integer, Class<?>> $paramBinds = this.getParamBinds();
        result = result * 59 + ($paramBinds == null ? 43 : ((Object)$paramBinds).hashCode());
        String $path = this.getPath();
        result = result * 59 + ($path == null ? 43 : $path.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        result = result * 59 + Arrays.deepHashCode(this.getPathPermissions());
        result = result * 59 + Arrays.deepHashCode((Object[])this.getPathSenderTypes());
        CommandExecutor $commandExecutor = this.getCommandExecutor();
        result = result * 59 + ($commandExecutor == null ? 43 : ((Object)$commandExecutor).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CommandPathMeta(commandMeta=" + this.getCommandMeta() + ", method=" + this.getMethod() + ", argAnnotations=" + this.getArgAnnotations() + ", argClasses=" + this.getArgClasses() + ", argNames=" + this.getArgNames() + ", argDisplayNames=" + this.getArgDisplayNames() + ", paramAnnotations=" + this.getParamAnnotations() + ", paramArgs=" + this.getParamArgs() + ", paramMultiArgs=" + this.getParamMultiArgs() + ", paramOptionalArgs=" + this.getParamOptionalArgs() + ", paramBinds=" + this.getParamBinds() + ", path=" + this.getPath() + ", description=" + this.getDescription() + ", async=" + this.isAsync() + ", pathPermissions=" + Arrays.deepToString(this.getPathPermissions()) + ", pathSenderTypes=" + Arrays.deepToString((Object[])this.getPathSenderTypes()) + ", commandExecutor=" + this.getCommandExecutor() + ")";
    }
}

