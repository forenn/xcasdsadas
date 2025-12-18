/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.bulk;

import cc.dreamcode.witch.libs.org.bson.BsonValue;
import java.util.Objects;

public class BulkWriteInsert {
    private final int index;
    private final BsonValue id;

    public BulkWriteInsert(int index, BsonValue id) {
        this.index = index;
        this.id = id;
    }

    public int getIndex() {
        return this.index;
    }

    public BsonValue getId() {
        return this.id;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        BulkWriteInsert that = (BulkWriteInsert)o;
        return this.index == that.index && Objects.equals(this.id, that.id);
    }

    public int hashCode() {
        return Objects.hash(this.index, this.id);
    }

    public String toString() {
        return "BulkWriteInsert{index=" + this.index + ", id=" + this.id + '}';
    }
}

