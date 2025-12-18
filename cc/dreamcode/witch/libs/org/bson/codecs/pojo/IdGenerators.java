/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.BsonObjectId;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.IdGenerator;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

public final class IdGenerators {
    public static final IdGenerator<ObjectId> OBJECT_ID_GENERATOR = new IdGenerator<ObjectId>(){

        @Override
        public ObjectId generate() {
            return new ObjectId();
        }

        @Override
        public Class<ObjectId> getType() {
            return ObjectId.class;
        }
    };
    public static final IdGenerator<BsonObjectId> BSON_OBJECT_ID_GENERATOR = new IdGenerator<BsonObjectId>(){

        @Override
        public BsonObjectId generate() {
            return new BsonObjectId();
        }

        @Override
        public Class<BsonObjectId> getType() {
            return BsonObjectId.class;
        }
    };
    public static final IdGenerator<String> STRING_ID_GENERATOR = new IdGenerator<String>(){

        @Override
        public String generate() {
            return OBJECT_ID_GENERATOR.generate().toHexString();
        }

        @Override
        public Class<String> getType() {
            return String.class;
        }
    };

    private IdGenerators() {
    }
}

