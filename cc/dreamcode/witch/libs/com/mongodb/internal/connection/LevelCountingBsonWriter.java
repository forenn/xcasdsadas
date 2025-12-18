/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.BsonWriterDecorator;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;

abstract class LevelCountingBsonWriter
extends BsonWriterDecorator {
    private int level = -1;

    LevelCountingBsonWriter(BsonWriter bsonWriter) {
        super(bsonWriter);
    }

    int getCurrentLevel() {
        return this.level;
    }

    @Override
    public void writeStartDocument(String name) {
        ++this.level;
        super.writeStartDocument(name);
    }

    @Override
    public void writeStartDocument() {
        ++this.level;
        super.writeStartDocument();
    }

    @Override
    public void writeEndDocument() {
        --this.level;
        super.writeEndDocument();
    }

    @Override
    public void writeStartArray() {
        ++this.level;
        super.writeStartArray();
    }

    @Override
    public void writeStartArray(String name) {
        ++this.level;
        super.writeStartArray(name);
    }

    @Override
    public void writeEndArray() {
        --this.level;
        super.writeEndArray();
    }
}

