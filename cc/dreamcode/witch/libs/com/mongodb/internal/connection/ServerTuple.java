/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.Server;

public class ServerTuple {
    private final Server server;
    private final ServerDescription serverDescription;

    public ServerTuple(Server server, ServerDescription serverDescription) {
        this.server = server;
        this.serverDescription = serverDescription;
    }

    public Server getServer() {
        return this.server;
    }

    public ServerDescription getServerDescription() {
        return this.serverDescription;
    }
}

