/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.document.ref;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import java.util.Optional;
import java.util.logging.Logger;

public abstract class Ref<T extends Document> {
    private static final boolean DEBUG = Boolean.parseBoolean(System.getProperty("okaeri.platform.debug", "false"));
    private static final Logger LOGGER = Logger.getLogger(Ref.class.getSimpleName());
    private final PersistencePath id;
    private final PersistencePath collection;
    private Class<? extends Document> valueType;
    private T value;
    private boolean fetched;
    private DocumentPersistence persistence;

    public Optional<T> get() {
        return Optional.ofNullable(this.fetched ? this.value : this.fetch());
    }

    public T fetch() {
        long start = System.currentTimeMillis();
        PersistenceCollection collection = PersistenceCollection.of(this.collection.getValue());
        this.value = this.persistence.read(collection, this.id).orElse(null);
        if (this.value != null) {
            this.value = this.value.into(this.valueType);
        }
        if (DEBUG) {
            long took = System.currentTimeMillis() - start;
            LOGGER.info("Fetched document reference for " + this.collection.getValue() + " [" + this.id.getValue() + "]: " + took + " ms");
        }
        this.fetched = true;
        return this.value;
    }

    public PersistencePath getId() {
        return this.id;
    }

    public PersistencePath getCollection() {
        return this.collection;
    }

    public Class<? extends Document> getValueType() {
        return this.valueType;
    }

    public T getValue() {
        return this.value;
    }

    public boolean isFetched() {
        return this.fetched;
    }

    public DocumentPersistence getPersistence() {
        return this.persistence;
    }

    public void setValueType(Class<? extends Document> valueType) {
        this.valueType = valueType;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void setFetched(boolean fetched) {
        this.fetched = fetched;
    }

    public void setPersistence(DocumentPersistence persistence) {
        this.persistence = persistence;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Ref)) {
            return false;
        }
        Ref other = (Ref)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isFetched() != other.isFetched()) {
            return false;
        }
        PersistencePath this$id = this.getId();
        PersistencePath other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        PersistencePath this$collection = this.getCollection();
        PersistencePath other$collection = other.getCollection();
        if (this$collection == null ? other$collection != null : !((Object)this$collection).equals(other$collection)) {
            return false;
        }
        Class<Document> this$valueType = this.getValueType();
        Class<Document> other$valueType = other.getValueType();
        if (this$valueType == null ? other$valueType != null : !this$valueType.equals(other$valueType)) {
            return false;
        }
        T this$value = this.getValue();
        T other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) {
            return false;
        }
        DocumentPersistence this$persistence = this.getPersistence();
        DocumentPersistence other$persistence = other.getPersistence();
        return !(this$persistence == null ? other$persistence != null : !this$persistence.equals(other$persistence));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Ref;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isFetched() ? 79 : 97);
        PersistencePath $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        PersistencePath $collection = this.getCollection();
        result = result * 59 + ($collection == null ? 43 : ((Object)$collection).hashCode());
        Class<Document> $valueType = this.getValueType();
        result = result * 59 + ($valueType == null ? 43 : $valueType.hashCode());
        T $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        DocumentPersistence $persistence = this.getPersistence();
        result = result * 59 + ($persistence == null ? 43 : $persistence.hashCode());
        return result;
    }

    public String toString() {
        return "Ref(id=" + this.getId() + ", collection=" + this.getCollection() + ", valueType=" + this.getValueType() + ", value=" + this.getValue() + ", fetched=" + this.isFetched() + ", persistence=" + this.getPersistence() + ")";
    }

    protected Ref(PersistencePath id, PersistencePath collection, Class<? extends Document> valueType, T value, boolean fetched, DocumentPersistence persistence) {
        this.id = id;
        this.collection = collection;
        this.valueType = valueType;
        this.value = value;
        this.fetched = fetched;
        this.persistence = persistence;
    }
}

