/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;

class NoOpFieldNameValidator
implements FieldNameValidator {
    NoOpFieldNameValidator() {
    }

    @Override
    public boolean validate(String fieldName) {
        return true;
    }

    @Override
    public FieldNameValidator getValidatorForField(String fieldName) {
        return this;
    }
}

