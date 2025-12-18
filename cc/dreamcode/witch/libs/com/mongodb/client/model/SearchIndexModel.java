/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;

public final class SearchIndexModel {
    @Nullable
    private final String name;
    private final Bson definition;

    public SearchIndexModel(Bson definition) {
        this.definition = Assertions.notNull("definition", definition);
        this.name = null;
    }

    public SearchIndexModel(String name, Bson definition) {
        this.definition = Assertions.notNull("definition", definition);
        this.name = Assertions.notNull("name", name);
    }

    public Bson getDefinition() {
        return this.definition;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public String toString() {
        return "SearchIndexModel{name=" + this.name + ", definition=" + this.definition + '}';
    }
}

