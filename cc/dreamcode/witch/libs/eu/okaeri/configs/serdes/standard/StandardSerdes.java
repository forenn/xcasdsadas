/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesRegistry;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.serializable.ConfigSerializableSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.ObjectToStringTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToBigDecimalTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToBigIntegerTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToBooleanTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToByteTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToCharacterTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToDoubleTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToFloatTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToIntegerTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToLongTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToShortTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToStringTransformer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.standard.StringToUuidTransformer;
import lombok.NonNull;

public class StandardSerdes
implements OkaeriSerdesPack {
    @Override
    public void register(@NonNull SerdesRegistry registry) {
        if (registry == null) {
            throw new NullPointerException("registry is marked non-null but is null");
        }
        registry.register(new ObjectToStringTransformer());
        registry.register(new StringToStringTransformer());
        registry.registerWithReversedToString(new StringToBigDecimalTransformer());
        registry.registerWithReversedToString(new StringToBigIntegerTransformer());
        registry.registerWithReversedToString(new StringToBooleanTransformer());
        registry.registerWithReversedToString(new StringToByteTransformer());
        registry.registerWithReversedToString(new StringToCharacterTransformer());
        registry.registerWithReversedToString(new StringToDoubleTransformer());
        registry.registerWithReversedToString(new StringToFloatTransformer());
        registry.registerWithReversedToString(new StringToIntegerTransformer());
        registry.registerWithReversedToString(new StringToLongTransformer());
        registry.registerWithReversedToString(new StringToShortTransformer());
        registry.registerWithReversedToString(new StringToUuidTransformer());
        registry.register(new ConfigSerializableSerializer());
    }
}

