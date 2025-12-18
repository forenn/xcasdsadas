/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import lombok.NonNull;

public class PersistenceEntity<V> {
    private PersistencePath path;
    private V value;

    public <T> PersistenceEntity<T> into(@NonNull T value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.value = value;
        return this;
    }

    public <T extends Document> PersistenceEntity<T> into(@NonNull Class<T> configClazz) {
        if (configClazz == null) {
            throw new NullPointerException("configClazz is marked non-null but is null");
        }
        return this.into(((Document)this.value).into(configClazz));
    }

    public PersistencePath getPath() {
        return this.path;
    }

    public V getValue() {
        return this.value;
    }

    public void setPath(PersistencePath path) {
        this.path = path;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PersistenceEntity)) {
            return false;
        }
        PersistenceEntity other = (PersistenceEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        PersistencePath this$path = this.getPath();
        PersistencePath other$path = other.getPath();
        if (this$path == null ? other$path != null : !((Object)this$path).equals(other$path)) {
            return false;
        }
        V this$value = this.getValue();
        V other$value = other.getValue();
        return !(this$value == null ? other$value != null : !this$value.equals(other$value));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PersistenceEntity;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        PersistencePath $path = this.getPath();
        result = result * 59 + ($path == null ? 43 : ((Object)$path).hashCode());
        V $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    public String toString() {
        return "PersistenceEntity(path=" + this.getPath() + ", value=" + this.getValue() + ")";
    }

    public PersistenceEntity(PersistencePath path, V value) {
        this.path = path;
        this.value = value;
    }
}

