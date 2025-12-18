/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationFormat;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.time.temporal.ChronoUnit;

@Target(value={ElementType.FIELD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface DurationSpec {
    public ChronoUnit fallbackUnit() default ChronoUnit.SECONDS;

    public DurationFormat format() default DurationFormat.SIMPLIFIED;
}

