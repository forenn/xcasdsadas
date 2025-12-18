/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.UpdateOptions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.WriteModel;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.List;

public final class UpdateManyModel<T>
extends WriteModel<T> {
    private final Bson filter;
    private final Bson update;
    private final List<? extends Bson> updatePipeline;
    private final UpdateOptions options;

    public UpdateManyModel(Bson filter, Bson update) {
        this(filter, update, new UpdateOptions());
    }

    public UpdateManyModel(Bson filter, Bson update, UpdateOptions options) {
        this.filter = Assertions.notNull("filter", filter);
        this.update = Assertions.notNull("update", update);
        this.updatePipeline = null;
        this.options = Assertions.notNull("options", options);
    }

    public UpdateManyModel(Bson filter, List<? extends Bson> update) {
        this(filter, update, new UpdateOptions());
    }

    public UpdateManyModel(Bson filter, List<? extends Bson> update, UpdateOptions options) {
        this.filter = Assertions.notNull("filter", filter);
        this.update = null;
        this.updatePipeline = update;
        this.options = Assertions.notNull("options", options);
    }

    public Bson getFilter() {
        return this.filter;
    }

    @Nullable
    public Bson getUpdate() {
        return this.update;
    }

    @Nullable
    public List<? extends Bson> getUpdatePipeline() {
        return this.updatePipeline;
    }

    public UpdateOptions getOptions() {
        return this.options;
    }

    public String toString() {
        return "UpdateManyModel{filter=" + this.filter + ", update=" + (this.update != null ? this.update : this.updatePipeline) + ", options=" + this.options + '}';
    }
}

