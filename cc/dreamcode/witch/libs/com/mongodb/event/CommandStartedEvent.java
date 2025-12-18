/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandEvent;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;

public final class CommandStartedEvent
extends CommandEvent {
    private final BsonDocument command;

    public CommandStartedEvent(@Nullable RequestContext requestContext, long operationId, int requestId, ConnectionDescription connectionDescription, String databaseName, String commandName, BsonDocument command) {
        super(requestContext, operationId, requestId, connectionDescription, databaseName, commandName);
        this.command = command;
    }

    public BsonDocument getCommand() {
        return this.command;
    }
}

