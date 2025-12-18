/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;

public class DropCollectionOptions {
    private Bson encryptedFields;

    @Nullable
    @Beta(value={Beta.Reason.SERVER})
    public Bson getEncryptedFields() {
        return this.encryptedFields;
    }

    @Beta(value={Beta.Reason.SERVER})
    public DropCollectionOptions encryptedFields(@Nullable Bson encryptedFields) {
        this.encryptedFields = encryptedFields;
        return this;
    }

    public String toString() {
        return "DropCollectionOptions{, encryptedFields=" + this.encryptedFields + '}';
    }
}

