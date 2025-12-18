/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.ExplainVerbosity;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.ReadOperation;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;

public interface ExplainableReadOperation<T>
extends ReadOperation<T> {
    public <R> ReadOperation<R> asExplainableOperation(@Nullable ExplainVerbosity var1, Decoder<R> var2);
}

