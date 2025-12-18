/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.org.bson.BSONObject;

public interface DBObject
extends BSONObject {
    public void markAsPartialObject();

    public boolean isPartialObject();
}

