/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.org.bson.BsonBoolean;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

@Immutable
public final class ReadPreferenceHedgeOptions {
    private final boolean enabled;

    public boolean isEnabled() {
        return this.enabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public BsonDocument toBsonDocument() {
        return new BsonDocument("enabled", new BsonBoolean(this.enabled));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ReadPreferenceHedgeOptions that = (ReadPreferenceHedgeOptions)o;
        return this.enabled == that.enabled;
    }

    public int hashCode() {
        return this.enabled ? 1 : 0;
    }

    public String toString() {
        return "ReadPreferenceHedgeOptions{enabled=" + this.enabled + '}';
    }

    private ReadPreferenceHedgeOptions(Builder builder) {
        this.enabled = builder.enabled;
    }

    public static final class Builder {
        private boolean enabled;

        public Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public ReadPreferenceHedgeOptions build() {
            return new ReadPreferenceHedgeOptions(this);
        }

        private Builder() {
        }
    }
}

