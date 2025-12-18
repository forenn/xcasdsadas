/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonCreator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonProperty;
import java.util.Objects;

public final class SplitEvent {
    private final int fragment;
    private final int of;

    @BsonCreator
    public SplitEvent(@BsonProperty(value="fragment") int fragment, @BsonProperty(value="of") int of) {
        this.fragment = fragment;
        this.of = of;
    }

    public int getFragment() {
        return this.fragment;
    }

    public int getOf() {
        return this.of;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        SplitEvent that = (SplitEvent)o;
        return this.fragment == that.fragment && this.of == that.of;
    }

    public int hashCode() {
        return Objects.hash(this.fragment, this.of);
    }

    public String toString() {
        return "SplitEvent{fragment=" + this.fragment + ", of=" + this.of + '}';
    }
}

