/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandInput;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandPathMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandScheduler;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Args;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bind.BindService;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidInputException;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidPermissionException;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.exception.InvalidSenderException;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.ResolverService;
import cc.dreamcode.witch.libs.cc.dreamcode.command.result.ResultService;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.StringUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.object.Duo;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Generated;
import lombok.NonNull;

public class CommandExecutor {
    private final CommandMeta commandMeta;
    private final CommandPathMeta commandPathMeta;

    public void execute(@NonNull CommandScheduler commandScheduler, @NonNull ResolverService resolverService, @NonNull BindService bindService, @NonNull ResultService resultService, @NonNull DreamSender<?> sender, @NonNull CommandInput commandInput) {
        if (commandScheduler == null) {
            throw new NullPointerException("commandScheduler is marked non-null but is null");
        }
        if (resolverService == null) {
            throw new NullPointerException("resolverService is marked non-null but is null");
        }
        if (bindService == null) {
            throw new NullPointerException("bindService is marked non-null but is null");
        }
        if (resultService == null) {
            throw new NullPointerException("resultService is marked non-null but is null");
        }
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (commandInput == null) {
            throw new NullPointerException("commandInput is marked non-null but is null");
        }
        List<DreamSender.Type> senderTypes = this.commandPathMeta.getSendersType();
        if (!senderTypes.isEmpty() && !senderTypes.contains((Object)sender.getType())) {
            throw new InvalidSenderException(senderTypes, "Sender type is unacceptable (" + (Object)((Object)sender.getType()) + ")");
        }
        for (String permission : this.commandPathMeta.getPermissions()) {
            if (sender.hasPermission(permission)) continue;
            throw new InvalidPermissionException(permission, "Sender permission not found (" + permission + ")");
        }
        String path = this.commandPathMeta.getPath();
        ListBuilder<Object> objects = new ListBuilder<Object>();
        int pathLength = path.isEmpty() ? 0 : path.split(" ").length;
        String[] params = new String[commandInput.getArguments().length - pathLength];
        System.arraycopy(commandInput.getArguments(), pathLength, params, 0, params.length);
        AtomicInteger atomicArg = new AtomicInteger();
        for (int index = 0; index < this.commandPathMeta.getMethod().getParameterCount(); ++index) {
            Class<?> paramType;
            if (this.getCommandPathMeta().getParamArgs().containsKey(index)) {
                String input2 = params[atomicArg.get()];
                Class<?> paramType2 = new ArrayList(this.getCommandPathMeta().getParamArgs().values()).get(atomicArg.get());
                Optional<?> optionalObject = resolverService.resolve(paramType2, input2);
                if (!optionalObject.isPresent()) {
                    throw new InvalidInputException(paramType2, input2, "Cannot resolve param " + input2 + " as a " + paramType2.getSimpleName());
                }
                objects.add(optionalObject.get());
                atomicArg.incrementAndGet();
                continue;
            }
            if (this.getCommandPathMeta().getParamOptionalArgs().containsKey(index)) {
                Duo<Class<?>, Boolean> paramOptDuo = this.getCommandPathMeta().getParamOptionalArgs().get(index);
                Class<?> rawType = paramOptDuo.getFirst();
                boolean optional = paramOptDuo.getSecond();
                if (params.length <= atomicArg.get()) {
                    objects.add(optional ? Optional.empty() : null);
                    atomicArg.incrementAndGet();
                    continue;
                }
                String input3 = params[atomicArg.get()];
                Optional<?> optionalObject = resolverService.resolve(rawType, input3);
                if (!optionalObject.isPresent()) {
                    throw new InvalidInputException(rawType, input3, "Cannot resolve optional-param " + input3 + " as a " + rawType.getSimpleName());
                }
                objects.add(optional ? optionalObject : optionalObject.get());
                atomicArg.incrementAndGet();
                continue;
            }
            if (this.commandPathMeta.getParamMultiArgs().containsKey(index)) {
                paramType = this.commandPathMeta.getParamMultiArgs().get(index);
                Optional<Annotation> optionalAnnotation = Arrays.stream(this.commandPathMeta.getParamAnnotations().get(index)).filter(annotation -> annotation.annotationType().equals(Args.class)).findAny();
                if (!optionalAnnotation.isPresent()) {
                    throw new RuntimeException("Annotation @Args not found (critical bug)");
                }
                Args args = (Args)optionalAnnotation.get();
                String skip = StringUtil.join(params, " ", args.min() == -1 ? 0 : Math.min(args.min(), params.length), args.max() == -1 ? params.length : Math.min(args.max(), params.length));
                Object[] array = Arrays.stream(skip.split(" ")).map(input -> {
                    Optional<?> optionalObject = resolverService.resolve(paramType.getComponentType(), (String)input);
                    if (!optionalObject.isPresent()) {
                        throw new InvalidInputException(paramType, (String)input, "Cannot resolve param " + input + " as a " + paramType.getSimpleName());
                    }
                    return optionalObject.get();
                }).toArray();
                objects.add(resolverService.resolveArray(paramType, array).orElseThrow(() -> new InvalidInputException(paramType, skip, "Cannot resolve part of array: " + paramType)));
                continue;
            }
            if (!this.commandPathMeta.getParamBinds().containsKey(index)) continue;
            paramType = this.commandPathMeta.getParamBinds().get(index);
            Optional<?> optionalObject = bindService.resolveBind(paramType, sender);
            if (!optionalObject.isPresent()) {
                throw new RuntimeException("Cannot resolve bind: " + paramType.getSimpleName());
            }
            objects.add(optionalObject.get());
        }
        Runnable invoke = () -> {
            try {
                Object object = this.commandPathMeta.getMethod().invoke(this.commandMeta.getCommandInstance(), objects.build().toArray());
                if (object != null) {
                    resultService.resolveResult(sender, object.getClass(), object);
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException("Cannot invoke command-path /" + this.commandMeta.getCommandContext().getName() + " " + this.commandPathMeta.getPath(), e);
            }
        };
        if (this.commandPathMeta.isAsync()) {
            commandScheduler.async(invoke);
        } else {
            commandScheduler.sync(invoke);
        }
    }

    @Generated
    public CommandExecutor(CommandMeta commandMeta, CommandPathMeta commandPathMeta) {
        this.commandMeta = commandMeta;
        this.commandPathMeta = commandPathMeta;
    }

    @Generated
    public CommandMeta getCommandMeta() {
        return this.commandMeta;
    }

    @Generated
    public CommandPathMeta getCommandPathMeta() {
        return this.commandPathMeta;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandExecutor)) {
            return false;
        }
        CommandExecutor other = (CommandExecutor)o;
        if (!other.canEqual(this)) {
            return false;
        }
        CommandMeta this$commandMeta = this.getCommandMeta();
        CommandMeta other$commandMeta = other.getCommandMeta();
        if (this$commandMeta == null ? other$commandMeta != null : !((Object)this$commandMeta).equals(other$commandMeta)) {
            return false;
        }
        CommandPathMeta this$commandPathMeta = this.getCommandPathMeta();
        CommandPathMeta other$commandPathMeta = other.getCommandPathMeta();
        return !(this$commandPathMeta == null ? other$commandPathMeta != null : !((Object)this$commandPathMeta).equals(other$commandPathMeta));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CommandExecutor;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        CommandMeta $commandMeta = this.getCommandMeta();
        result = result * 59 + ($commandMeta == null ? 43 : ((Object)$commandMeta).hashCode());
        CommandPathMeta $commandPathMeta = this.getCommandPathMeta();
        result = result * 59 + ($commandPathMeta == null ? 43 : ((Object)$commandPathMeta).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CommandExecutor(commandMeta=" + this.getCommandMeta() + ", commandPathMeta=" + this.getCommandPathMeta() + ")";
    }
}

