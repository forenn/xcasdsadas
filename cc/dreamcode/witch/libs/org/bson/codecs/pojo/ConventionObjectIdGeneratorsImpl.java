/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.BsonObjectId;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModelBuilder;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.Convention;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.IdGenerators;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyModelBuilder;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;

final class ConventionObjectIdGeneratorsImpl
implements Convention {
    ConventionObjectIdGeneratorsImpl() {
    }

    @Override
    public void apply(ClassModelBuilder<?> classModelBuilder) {
        PropertyModelBuilder<?> idProperty;
        if (classModelBuilder.getIdGenerator() == null && classModelBuilder.getIdPropertyName() != null && (idProperty = classModelBuilder.getProperty(classModelBuilder.getIdPropertyName())) != null) {
            Class<?> idType = idProperty.getTypeData().getType();
            if (classModelBuilder.getIdGenerator() == null && idType.equals(ObjectId.class)) {
                classModelBuilder.idGenerator(IdGenerators.OBJECT_ID_GENERATOR);
            } else if (classModelBuilder.getIdGenerator() == null && idType.equals(BsonObjectId.class)) {
                classModelBuilder.idGenerator(IdGenerators.BSON_OBJECT_ID_GENERATOR);
            } else if (classModelBuilder.getIdGenerator() == null && idType.equals(String.class) && idProperty.getBsonRepresentation() == BsonType.OBJECT_ID) {
                classModelBuilder.idGenerator(IdGenerators.STRING_ID_GENERATOR);
            }
        }
    }
}

