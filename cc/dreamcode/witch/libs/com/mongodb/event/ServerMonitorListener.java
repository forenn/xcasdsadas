/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatFailedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatStartedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerHeartbeatSucceededEvent;
import java.util.EventListener;

public interface ServerMonitorListener
extends EventListener {
    default public void serverHearbeatStarted(ServerHeartbeatStartedEvent event) {
    }

    default public void serverHeartbeatSucceeded(ServerHeartbeatSucceededEvent event) {
    }

    default public void serverHeartbeatFailed(ServerHeartbeatFailedEvent event) {
    }
}

