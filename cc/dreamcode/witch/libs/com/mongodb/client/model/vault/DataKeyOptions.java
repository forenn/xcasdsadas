/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.vault;

import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import java.util.Arrays;
import java.util.List;

public class DataKeyOptions {
    private List<String> keyAltNames;
    private BsonDocument masterKey;
    private byte[] keyMaterial;

    public DataKeyOptions keyAltNames(List<String> keyAltNames) {
        this.keyAltNames = keyAltNames;
        return this;
    }

    public DataKeyOptions masterKey(BsonDocument masterKey) {
        this.masterKey = masterKey;
        return this;
    }

    public DataKeyOptions keyMaterial(byte[] keyMaterial) {
        this.keyMaterial = keyMaterial;
        return this;
    }

    @Nullable
    public List<String> getKeyAltNames() {
        return this.keyAltNames;
    }

    @Nullable
    public BsonDocument getMasterKey() {
        return this.masterKey;
    }

    @Nullable
    public byte[] getKeyMaterial() {
        return this.keyMaterial;
    }

    public String toString() {
        return "DataKeyOptions{keyAltNames=" + this.keyAltNames + ", masterKey=" + this.masterKey + ", keyMaterial=" + Arrays.toString(this.keyMaterial) + '}';
    }
}

