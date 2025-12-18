/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.event;

import cc.dreamcode.witch.libs.com.mongodb.event.ClusterClosedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ClusterDescriptionChangedEvent;
import cc.dreamcode.witch.libs.com.mongodb.event.ClusterOpeningEvent;
import java.util.EventListener;

public interface ClusterListener
extends EventListener {
    default public void clusterOpening(ClusterOpeningEvent event) {
    }

    default public void clusterClosed(ClusterClosedEvent event) {
    }

    default public void clusterDescriptionChanged(ClusterDescriptionChangedEvent event) {
    }
}

