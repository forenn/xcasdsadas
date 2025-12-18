/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.BSONException;
import cc.dreamcode.witch.libs.org.bson.BsonBinarySubType;

public enum UuidRepresentation {
    UNSPECIFIED,
    STANDARD,
    C_SHARP_LEGACY,
    JAVA_LEGACY,
    PYTHON_LEGACY;


    public BsonBinarySubType getSubtype() {
        switch (this) {
            case STANDARD: {
                return BsonBinarySubType.UUID_STANDARD;
            }
            case JAVA_LEGACY: 
            case PYTHON_LEGACY: 
            case C_SHARP_LEGACY: {
                return BsonBinarySubType.UUID_LEGACY;
            }
        }
        throw new BSONException(String.format("No BsonBinarySubType for %s", new Object[]{this}));
    }
}

