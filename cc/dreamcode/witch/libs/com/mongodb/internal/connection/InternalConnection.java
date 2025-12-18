/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.async.SingleResultCallback;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BufferProvider;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandMessage;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Connection;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ResponseBuffers;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.SessionContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.ByteBuf;
import cc.dreamcode.witch.libs.org.bson.codecs.Decoder;
import java.util.List;

public interface InternalConnection
extends BufferProvider {
    public static final int NOT_INITIALIZED_GENERATION = -1;

    public ConnectionDescription getDescription();

    public ServerDescription getInitialServerDescription();

    public void open();

    public void openAsync(SingleResultCallback<Void> var1);

    public void close();

    public boolean opened();

    public boolean isClosed();

    public int getGeneration();

    @Nullable
    public <T> T sendAndReceive(CommandMessage var1, Decoder<T> var2, SessionContext var3, RequestContext var4, OperationContext var5);

    public <T> void send(CommandMessage var1, Decoder<T> var2, SessionContext var3);

    public <T> T receive(Decoder<T> var1, SessionContext var2);

    default public <T> T receive(Decoder<T> decoder, SessionContext sessionContext, int additionalTimeout) {
        throw new UnsupportedOperationException();
    }

    public boolean hasMoreToCome();

    public <T> void sendAndReceiveAsync(CommandMessage var1, Decoder<T> var2, SessionContext var3, RequestContext var4, OperationContext var5, SingleResultCallback<T> var6);

    public void sendMessage(List<ByteBuf> var1, int var2);

    public ResponseBuffers receiveMessage(int var1);

    public void sendMessageAsync(List<ByteBuf> var1, int var2, SingleResultCallback<Void> var3);

    public void receiveMessageAsync(int var1, SingleResultCallback<ResponseBuffers> var2);

    default public void markAsPinned(Connection.PinningMode pinningMode) {
    }
}

