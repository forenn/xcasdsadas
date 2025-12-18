/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.BasicDBObject;
import cc.dreamcode.witch.libs.com.mongodb.DBObject;
import cc.dreamcode.witch.libs.com.mongodb.DBObjectFactory;
import java.util.List;

class BasicDBObjectFactory
implements DBObjectFactory {
    BasicDBObjectFactory() {
    }

    @Override
    public DBObject getInstance() {
        return new BasicDBObject();
    }

    @Override
    public DBObject getInstance(List<String> path) {
        return new BasicDBObject();
    }
}

