/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionCheckOutFailedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionCheckOutStartedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionCheckedInEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionCheckedOutEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionClosedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionCreatedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionPoolClearedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionPoolClosedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionPoolCreatedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionPoolReadyEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ConnectionReadyEvent;
import java.util.EventListener;

public interface ConnectionPoolListener
extends EventListener {
    default public void connectionPoolCreated(ConnectionPoolCreatedEvent event) {
    }

    default public void connectionPoolCleared(ConnectionPoolClearedEvent event) {
    }

    default public void connectionPoolReady(ConnectionPoolReadyEvent event) {
    }

    default public void connectionPoolClosed(ConnectionPoolClosedEvent event) {
    }

    default public void connectionCheckOutStarted(ConnectionCheckOutStartedEvent event) {
    }

    default public void connectionCheckedOut(ConnectionCheckedOutEvent event) {
    }

    default public void connectionCheckOutFailed(ConnectionCheckOutFailedEvent event) {
    }

    default public void connectionCheckedIn(ConnectionCheckedInEvent event) {
    }

    default public void connectionCreated(ConnectionCreatedEvent event) {
    }

    default public void connectionReady(ConnectionReadyEvent event) {
    }

    default public void connectionClosed(ConnectionClosedEvent event) {
    }
}

