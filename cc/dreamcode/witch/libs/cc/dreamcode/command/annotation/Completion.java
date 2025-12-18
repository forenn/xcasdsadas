/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.annotation;

import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.CompletionFilter;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Completions;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(value=Completions.class)
@Target(value={ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface Completion {
    public String arg();

    public String[] value();

    public CompletionFilter[] filter() default {};
}

