/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.injector;

import lombok.NonNull;

public class Injectable<T> {
    private final String name;
    private final T object;
    private final Class<T> type;

    public static <T> Injectable<T> of(@NonNull String name, @NonNull T object, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return new Injectable<T>(name, object, type);
    }

    public String getName() {
        return this.name;
    }

    public T getObject() {
        return this.object;
    }

    public Class<T> getType() {
        return this.type;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Injectable)) {
            return false;
        }
        Injectable other = (Injectable)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        T this$object = this.getObject();
        T other$object = other.getObject();
        if (this$object == null ? other$object != null : !this$object.equals(other$object)) {
            return false;
        }
        Class<T> this$type = this.getType();
        Class<T> other$type = other.getType();
        return !(this$type == null ? other$type != null : !this$type.equals(other$type));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Injectable;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        T $object = this.getObject();
        result = result * 59 + ($object == null ? 43 : $object.hashCode());
        Class<T> $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        return result;
    }

    public String toString() {
        return "Injectable(name=" + this.getName() + ", object=" + this.getObject() + ", type=" + this.getType() + ")";
    }

    private Injectable(String name, T object, Class<T> type) {
        this.name = name;
        this.object = object;
        this.type = type;
    }
}

