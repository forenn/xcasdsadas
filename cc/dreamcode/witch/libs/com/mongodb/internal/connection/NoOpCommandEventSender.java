/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.CommandEventSender;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ResponseBuffers;

class NoOpCommandEventSender
implements CommandEventSender {
    NoOpCommandEventSender() {
    }

    @Override
    public void sendStartedEvent() {
    }

    @Override
    public void sendFailedEvent(Throwable t) {
    }

    @Override
    public void sendSucceededEvent(ResponseBuffers responseBuffers) {
    }

    @Override
    public void sendSucceededEventForOneWayCommand() {
    }
}

