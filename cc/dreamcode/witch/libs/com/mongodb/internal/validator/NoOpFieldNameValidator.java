/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.validator;

import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;

public class NoOpFieldNameValidator
implements FieldNameValidator {
    @Override
    public boolean validate(String fieldName) {
        return true;
    }

    @Override
    public FieldNameValidator getValidatorForField(String fieldName) {
        return this;
    }
}

