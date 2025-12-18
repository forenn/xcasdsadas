/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonCreator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonProperty;
import java.util.Objects;

public final class TruncatedArray {
    private final String field;
    private final int newSize;

    @BsonCreator
    public TruncatedArray(@BsonProperty(value="field") String field, @BsonProperty(value="newSize") int newSize) {
        this.field = Assertions.notNull("field", field);
        Assertions.isTrueArgument("newSize >= 0", newSize >= 0);
        this.newSize = newSize;
    }

    public String getField() {
        return this.field;
    }

    public int getNewSize() {
        return this.newSize;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        TruncatedArray that = (TruncatedArray)o;
        return this.newSize == that.newSize && this.field.equals(that.field);
    }

    public int hashCode() {
        return Objects.hash(this.field, this.newSize);
    }

    public String toString() {
        return "TruncatedArray{field=" + this.field + ", newSize=" + this.newSize + '}';
    }
}

