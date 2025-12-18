/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.types;

import cc.dreamcode.witch.libs.org.bson.BsonBinarySubType;
import java.io.Serializable;
import java.util.Arrays;

public class Binary
implements Serializable {
    private static final long serialVersionUID = 7902997490338209467L;
    private final byte type;
    private final byte[] data;

    public Binary(byte[] data) {
        this(BsonBinarySubType.BINARY, data);
    }

    public Binary(BsonBinarySubType type, byte[] data) {
        this(type.getValue(), data);
    }

    public Binary(byte type, byte[] data) {
        this.type = type;
        this.data = (byte[])data.clone();
    }

    public byte getType() {
        return this.type;
    }

    public byte[] getData() {
        return (byte[])this.data.clone();
    }

    public int length() {
        return this.data.length;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Binary binary = (Binary)o;
        if (this.type != binary.type) {
            return false;
        }
        return Arrays.equals(this.data, binary.data);
    }

    public int hashCode() {
        int result = this.type;
        result = 31 * result + Arrays.hashCode(this.data);
        return result;
    }
}

