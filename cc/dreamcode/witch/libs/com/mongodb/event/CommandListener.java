/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.event.CommandFailedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandStartedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.CommandSucceededEvent;

public interface CommandListener {
    default public void commandStarted(CommandStartedEvent event) {
    }

    default public void commandSucceeded(CommandSucceededEvent event) {
    }

    default public void commandFailed(CommandFailedEvent event) {
    }
}

