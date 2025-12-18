/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesRegistry;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.InstantTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.LocaleTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.PatternTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationAttachmentResolver;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationTransformer;
import lombok.NonNull;

public class SerdesCommons
implements OkaeriSerdesPack {
    @Override
    public void register(@NonNull SerdesRegistry registry) {
        if (registry == null) {
            throw new NullPointerException("registry is marked non-null but is null");
        }
        registry.register(new DurationTransformer());
        registry.register(new DurationAttachmentResolver());
        registry.register(new InstantTransformer());
        registry.register(new LocaleTransformer());
        registry.register(new PatternTransformer());
    }
}

