/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public class MongoInterruptedException
extends MongoException {
    private static final long serialVersionUID = -4110417867718417860L;

    public MongoInterruptedException(@Nullable String message, @Nullable Exception e) {
        super(message, e);
    }
}

