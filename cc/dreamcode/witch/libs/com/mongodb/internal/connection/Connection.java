/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.ReferenceCounted;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.SplittablePayload;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;

@ThreadSafe
public interface Connection
extends ReferenceCounted {
    @Override
    public Connection retain();

    public ConnectionDescription getDescription();

    @Nullable
    public <T> T command(String var1, BsonDocument var2, FieldNameValidator var3, @Nullable ReadPreference var4, Decoder<T> var5, BindingContext var6);

    @Nullable
    public <T> T command(String var1, BsonDocument var2, FieldNameValidator var3, @Nullable ReadPreference var4, Decoder<T> var5, BindingContext var6, boolean var7, @Nullable SplittablePayload var8, @Nullable FieldNameValidator var9);

    public void markAsPinned(PinningMode var1);

    public static enum PinningMode {
        CURSOR,
        TRANSACTION;

    }
}

