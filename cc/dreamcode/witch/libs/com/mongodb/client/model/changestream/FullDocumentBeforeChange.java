/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;

public enum FullDocumentBeforeChange {
    DEFAULT("default"),
    OFF("off"),
    WHEN_AVAILABLE("whenAvailable"),
    REQUIRED("required");

    private final String value;

    public String getValue() {
        return this.value;
    }

    private FullDocumentBeforeChange(String value) {
        this.value = value;
    }

    public static FullDocumentBeforeChange fromString(String value) {
        Assertions.assertNotNull(value);
        for (FullDocumentBeforeChange fullDocumentBeforeChange : FullDocumentBeforeChange.values()) {
            if (!value.equals(fullDocumentBeforeChange.value)) continue;
            return fullDocumentBeforeChange;
        }
        throw new IllegalArgumentException(String.format("'%s' is not a valid FullDocumentBeforeChange", value));
    }
}

