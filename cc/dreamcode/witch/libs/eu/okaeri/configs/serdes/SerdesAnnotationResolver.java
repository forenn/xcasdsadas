/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContextAttachment;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Optional;
import lombok.NonNull;

public interface SerdesAnnotationResolver<A extends Annotation, D extends SerdesContextAttachment> {
    public Class<A> getAnnotationType();

    public Optional<D> resolveAttachment(@NonNull Field var1, @NonNull A var2);
}

