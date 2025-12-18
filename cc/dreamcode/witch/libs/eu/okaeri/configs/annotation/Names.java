/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.annotation;

import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.NameModifier;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.NameStrategy;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Deprecated
@Target(value={ElementType.TYPE})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface Names {
    public NameStrategy strategy();

    public NameModifier modifier() default NameModifier.NONE;
}

