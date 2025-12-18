/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.resource;

import cc.dreamcode.witch.libs.net.kyori.adventure.resource.ResourcePackCallback;

final class ResourcePackCallbacks {
    static final ResourcePackCallback NO_OP = (uuid, status, audience) -> {};

    private ResourcePackCallbacks() {
    }
}

