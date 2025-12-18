/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;

@Immutable
public class InternalConnectionInitializationDescription {
    private final ConnectionDescription connectionDescription;
    private final ServerDescription serverDescription;

    public InternalConnectionInitializationDescription(ConnectionDescription connectionDescription, ServerDescription serverDescription) {
        this.connectionDescription = connectionDescription;
        this.serverDescription = serverDescription;
    }

    public ConnectionDescription getConnectionDescription() {
        return this.connectionDescription;
    }

    public ServerDescription getServerDescription() {
        return this.serverDescription;
    }

    public InternalConnectionInitializationDescription withConnectionDescription(ConnectionDescription connectionDescription) {
        return new InternalConnectionInitializationDescription(connectionDescription, this.serverDescription);
    }
}

