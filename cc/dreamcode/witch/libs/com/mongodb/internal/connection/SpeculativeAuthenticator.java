/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

interface SpeculativeAuthenticator {
    @Nullable
    default public BsonDocument createSpeculativeAuthenticateCommand(InternalConnection connection) {
        return null;
    }

    @Nullable
    default public BsonDocument getSpeculativeAuthenticateResponse() {
        return null;
    }

    default public void setSpeculativeAuthenticateResponse(BsonDocument response) {
    }
}

