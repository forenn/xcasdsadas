/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.event.ServerClosedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerDescriptionChangedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ServerOpeningEvent;
import java.util.EventListener;

public interface ServerListener
extends EventListener {
    default public void serverOpening(ServerOpeningEvent event) {
    }

    default public void serverClosed(ServerClosedEvent event) {
    }

    default public void serverDescriptionChanged(ServerDescriptionChangedEvent event) {
    }
}

