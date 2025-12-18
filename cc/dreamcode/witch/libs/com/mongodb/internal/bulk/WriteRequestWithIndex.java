/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.bulk;

import cc.dreamcode.witch.libs.com.mongodb.internal.bulk.WriteRequest;

public class WriteRequestWithIndex {
    private final int index;
    private final WriteRequest writeRequest;

    public WriteRequestWithIndex(WriteRequest writeRequest, int index) {
        this.writeRequest = writeRequest;
        this.index = index;
    }

    public int getIndex() {
        return this.index;
    }

    public WriteRequest getWriteRequest() {
        return this.writeRequest;
    }

    public WriteRequest.Type getType() {
        return this.writeRequest.getType();
    }
}

