/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation.DocumentIndex;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.TYPE})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface DocumentCollection {
    public String path();

    public int keyLength();

    public boolean autofixIndexes() default true;

    public DocumentIndex[] indexes() default {};
}

