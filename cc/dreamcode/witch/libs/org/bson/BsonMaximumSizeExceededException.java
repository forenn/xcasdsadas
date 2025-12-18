/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.BsonSerializationException;

public class BsonMaximumSizeExceededException
extends BsonSerializationException {
    private static final long serialVersionUID = 8725368828269129777L;

    public BsonMaximumSizeExceededException(String message) {
        super(message);
    }
}

