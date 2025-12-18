/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ContextProvider;
import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;

@ThreadSafe
public interface SynchronousContextProvider
extends ContextProvider {
    public RequestContext getContext();
}

