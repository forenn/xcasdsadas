/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;

public enum ServerApiVersion {
    V1("1");

    private final String versionString;

    private ServerApiVersion(String versionString) {
        this.versionString = versionString;
    }

    public String getValue() {
        return this.versionString;
    }

    public static ServerApiVersion findByValue(String value) {
        switch (value) {
            case "1": {
                return V1;
            }
        }
        throw new MongoClientException("Unsupported server API version: " + value);
    }
}

