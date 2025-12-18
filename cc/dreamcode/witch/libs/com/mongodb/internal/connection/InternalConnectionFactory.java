/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerId;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ConnectionGenerationSupplier;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.InternalConnection;
import cc.dreamcode.witch.libs.com.mongodb.lang.NonNull;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

@ThreadSafe
interface InternalConnectionFactory {
    default public InternalConnection create(ServerId serverId) {
        return this.create(serverId, new ConnectionGenerationSupplier(){

            @Override
            public int getGeneration() {
                return 0;
            }

            @Override
            public int getGeneration(@NonNull ObjectId serviceId) {
                return 0;
            }
        });
    }

    public InternalConnection create(ServerId var1, ConnectionGenerationSupplier var2);
}

