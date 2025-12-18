/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoServerException;
import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.WriteError;
import java.util.Collection;
import java.util.Collections;

public class MongoWriteException
extends MongoServerException {
    private static final long serialVersionUID = -1906795074458258147L;
    private final WriteError error;

    @Deprecated
    public MongoWriteException(WriteError error, ServerAddress serverAddress) {
        this(error, serverAddress, Collections.emptySet());
    }

    public MongoWriteException(WriteError error, ServerAddress serverAddress, Collection<String> errorLabels) {
        super(error.getCode(), "Write operation error on server " + serverAddress + ". Write error: " + error + ".", serverAddress);
        this.error = error;
        this.addLabels(errorLabels);
    }

    public WriteError getError() {
        return this.error;
    }
}

