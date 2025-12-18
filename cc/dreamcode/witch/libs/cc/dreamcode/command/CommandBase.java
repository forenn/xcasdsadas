/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command;

import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandPathMeta;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import java.lang.reflect.Method;
import java.util.List;
import lombok.NonNull;

public interface CommandBase {
    default public List<CommandPathMeta> getCommandPaths(@NonNull CommandMeta commandMeta) {
        if (commandMeta == null) {
            throw new NullPointerException("commandMeta is marked non-null but is null");
        }
        ListBuilder<CommandPathMeta> executors = new ListBuilder<CommandPathMeta>();
        for (Method declaredMethod : this.getClass().getDeclaredMethods()) {
            declaredMethod.setAccessible(true);
            Executor executor = declaredMethod.getAnnotation(Executor.class);
            if (executor == null) continue;
            CommandPathMeta commandPathMeta = new CommandPathMeta(commandMeta, declaredMethod, executor);
            executors.add(commandPathMeta);
        }
        return executors.build();
    }
}

