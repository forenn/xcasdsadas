/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref.Ref;
import lombok.NonNull;

public class EagerRef<T extends Document>
extends Ref<T> {
    protected EagerRef(@NonNull PersistencePath id, @NonNull PersistencePath collection, @NonNull Class<? extends Document> valueType, T value, boolean fetched, @NonNull DocumentPersistence persistence) {
        super(id, collection, valueType, value, fetched, persistence);
        if (id == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (valueType == null) {
            throw new NullPointerException("valueType is marked non-null but is null");
        }
        if (persistence == null) {
            throw new NullPointerException("persistence is marked non-null but is null");
        }
    }

    public static <A extends Document> EagerRef<A> of(@NonNull A document) {
        if (document == null) {
            throw new NullPointerException("document is marked non-null but is null");
        }
        PersistencePath path = document.getPath();
        PersistenceCollection collection = document.getCollection();
        DocumentPersistence persistence = document.getPersistence();
        return new EagerRef<A>(path, collection, document.getClass(), document, true, persistence);
    }
}

