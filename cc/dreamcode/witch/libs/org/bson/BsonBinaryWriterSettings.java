/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

public class BsonBinaryWriterSettings {
    private final int maxDocumentSize;

    public BsonBinaryWriterSettings(int maxDocumentSize) {
        this.maxDocumentSize = maxDocumentSize;
    }

    public BsonBinaryWriterSettings() {
        this(Integer.MAX_VALUE);
    }

    public int getMaxDocumentSize() {
        return this.maxDocumentSize;
    }
}

