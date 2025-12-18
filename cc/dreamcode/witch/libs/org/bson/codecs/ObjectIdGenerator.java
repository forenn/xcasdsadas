/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.codecs.IdGenerator;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

public class ObjectIdGenerator
implements IdGenerator {
    @Override
    public Object generate() {
        return new ObjectId();
    }
}

