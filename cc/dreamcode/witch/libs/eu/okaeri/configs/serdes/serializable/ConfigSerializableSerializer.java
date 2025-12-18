/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.serializable;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.serializable.ConfigSerializable;
import java.lang.reflect.Method;
import lombok.NonNull;

public class ConfigSerializableSerializer
implements ObjectSerializer<ConfigSerializable> {
    @Override
    public boolean supports(@NonNull Class<? super ConfigSerializable> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return ConfigSerializable.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull ConfigSerializable object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        object.serialize(data, generics);
    }

    @Override
    public ConfigSerializable deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        Method deserializeMethod;
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        try {
            deserializeMethod = generics.getType().getMethod("deserialize", DeserializationData.class, GenericsDeclaration.class);
        } catch (NoSuchMethodException exception) {
            throw new RuntimeException("public static " + generics.getType().getSimpleName() + " deserialize(DeserializationData, GenericsDeclaration) method missing in ConfigSerializable " + generics.getType(), exception);
        }
        return (ConfigSerializable)deserializeMethod.invoke(null, data, generics);
    }
}

