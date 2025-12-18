/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.bulk;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.Collation;
import cc.dreamcode.witch.libs.com.mongodb.internal.bulk.WriteRequest;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public final class DeleteRequest
extends WriteRequest {
    private final BsonDocument filter;
    private boolean isMulti = true;
    private Collation collation;
    private BsonDocument hint;
    private String hintString;

    public DeleteRequest(BsonDocument filter) {
        this.filter = Assertions.notNull("filter", filter);
    }

    public BsonDocument getFilter() {
        return this.filter;
    }

    public DeleteRequest multi(boolean isMulti) {
        this.isMulti = isMulti;
        return this;
    }

    public boolean isMulti() {
        return this.isMulti;
    }

    @Nullable
    public Collation getCollation() {
        return this.collation;
    }

    public DeleteRequest collation(@Nullable Collation collation) {
        this.collation = collation;
        return this;
    }

    @Nullable
    public BsonDocument getHint() {
        return this.hint;
    }

    public DeleteRequest hint(@Nullable BsonDocument hint) {
        this.hint = hint;
        return this;
    }

    @Nullable
    public String getHintString() {
        return this.hintString;
    }

    public DeleteRequest hintString(@Nullable String hint) {
        this.hintString = hint;
        return this;
    }

    @Override
    public WriteRequest.Type getType() {
        return WriteRequest.Type.DELETE;
    }
}

