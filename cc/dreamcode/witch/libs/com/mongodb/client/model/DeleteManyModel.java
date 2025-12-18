/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.DeleteOptions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.WriteModel;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;

public final class DeleteManyModel<T>
extends WriteModel<T> {
    private final Bson filter;
    private final DeleteOptions options;

    public DeleteManyModel(Bson filter) {
        this(filter, new DeleteOptions());
    }

    public DeleteManyModel(Bson filter, DeleteOptions options) {
        this.filter = Assertions.notNull("filter", filter);
        this.options = Assertions.notNull("options", options);
    }

    public Bson getFilter() {
        return this.filter;
    }

    public DeleteOptions getOptions() {
        return this.options;
    }

    public String toString() {
        return "DeleteManyModel{filter=" + this.filter + ", options=" + this.options + '}';
    }
}

