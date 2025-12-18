/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.util.Vector
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.serializer;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import lombok.NonNull;
import org.bukkit.util.Vector;

public class VectorSerializer
implements ObjectSerializer<Vector> {
    @Override
    public boolean supports(@NonNull Class<? super Vector> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return Vector.class.isAssignableFrom(type);
    }

    @Override
    public void serialize(@NonNull Vector object, @NonNull SerializationData data, @NonNull GenericsDeclaration generics) {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        data.add("x", object.getX());
        data.add("y", object.getY());
        data.add("z", object.getZ());
    }

    @Override
    public Vector deserialize(@NonNull DeserializationData data, @NonNull GenericsDeclaration generics) {
        if (data == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (generics == null) {
            throw new NullPointerException("generics is marked non-null but is null");
        }
        double x = data.get("x", Double.TYPE);
        double y = data.get("y", Double.TYPE);
        double z = data.get("z", Double.TYPE);
        return new Vector(x, y, z);
    }
}

