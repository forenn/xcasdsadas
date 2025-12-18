/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public class MongoClientException
extends MongoException {
    private static final long serialVersionUID = -5127414714432646066L;

    public MongoClientException(String message) {
        super(message);
    }

    public MongoClientException(String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}

