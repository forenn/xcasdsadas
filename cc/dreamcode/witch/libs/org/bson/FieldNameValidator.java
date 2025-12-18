/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;

public interface FieldNameValidator {
    public boolean validate(String var1);

    default public String getValidationErrorMessage(String fieldName) {
        Assertions.isTrue(fieldName + " is valid", !this.validate(fieldName));
        return String.format("Invalid BSON field name %s", fieldName);
    }

    public FieldNameValidator getValidatorForField(String var1);

    default public void start() {
    }

    default public void end() {
    }
}

