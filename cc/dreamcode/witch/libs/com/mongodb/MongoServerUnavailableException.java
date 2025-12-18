/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;

public final class MongoServerUnavailableException
extends MongoClientException {
    private static final long serialVersionUID = 5465094535584085700L;

    public MongoServerUnavailableException(String message) {
        super(message);
    }
}

