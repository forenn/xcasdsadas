/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref;

import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.DeserializationData;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.ObjectSerializer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerializationData;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref.EagerRef;
import lombok.NonNull;

public class EagerRefSerializer
implements ObjectSerializer<EagerRef<? extends Document>> {
    private final DocumentPersistence persistence;

    @Override
    public boolean supports(@NonNull Class clazz) {
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        return EagerRef.class.isAssignableFrom(clazz);
    }

    @Override
    public void serialize(@NonNull EagerRef eagerRef, @NonNull SerializationData serializationData, @NonNull GenericsDeclaration genericsDeclaration) {
        if (eagerRef == null) {
            throw new NullPointerException("eagerRef is marked non-null but is null");
        }
        if (serializationData == null) {
            throw new NullPointerException("serializationData is marked non-null but is null");
        }
        if (genericsDeclaration == null) {
            throw new NullPointerException("genericsDeclaration is marked non-null but is null");
        }
        serializationData.add("_id", eagerRef.getId().getValue());
        serializationData.add("_collection", eagerRef.getCollection().getValue());
    }

    @Override
    public EagerRef<? extends Document> deserialize(@NonNull DeserializationData deserializationData, @NonNull GenericsDeclaration genericsDeclaration) {
        if (deserializationData == null) {
            throw new NullPointerException("deserializationData is marked non-null but is null");
        }
        if (genericsDeclaration == null) {
            throw new NullPointerException("genericsDeclaration is marked non-null but is null");
        }
        PersistencePath id = PersistencePath.of(deserializationData.get("_id", String.class));
        PersistencePath collection = PersistencePath.of(deserializationData.get("_collection", String.class));
        GenericsDeclaration subtype = genericsDeclaration.getSubtypeAtOrNull(0);
        if (subtype == null) {
            throw new IllegalArgumentException("cannot create LazyRef from " + genericsDeclaration);
        }
        Class<?> type = subtype.getType();
        EagerRef<Object> ref = new EagerRef<Object>(id, collection, type, null, false, this.persistence);
        ref.fetch();
        return ref;
    }

    public EagerRefSerializer(DocumentPersistence persistence) {
        this.persistence = persistence;
    }
}

