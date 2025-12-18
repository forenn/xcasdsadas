/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesAnnotationResolver;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationSpec;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationSpecData;
import java.lang.reflect.Field;
import java.util.Optional;
import lombok.NonNull;

public class DurationAttachmentResolver
implements SerdesAnnotationResolver<DurationSpec, DurationSpecData> {
    @Override
    public Class<DurationSpec> getAnnotationType() {
        return DurationSpec.class;
    }

    @Override
    public Optional<DurationSpecData> resolveAttachment(@NonNull Field field, @NonNull DurationSpec annotation) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        if (annotation == null) {
            throw new NullPointerException("annotation is marked non-null but is null");
        }
        return Optional.of(DurationSpecData.of(annotation.fallbackUnit(), annotation.format()));
    }
}

