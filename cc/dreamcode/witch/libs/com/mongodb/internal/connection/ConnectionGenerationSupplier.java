/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.lang.NonNull;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

@ThreadSafe
interface ConnectionGenerationSupplier {
    public int getGeneration();

    public int getGeneration(@NonNull ObjectId var1);
}

