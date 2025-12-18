/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.validator;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.internal.validator.NoOpFieldNameValidator;
import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;
import java.util.Arrays;
import java.util.List;

public class ReplacingDocumentFieldNameValidator
implements FieldNameValidator {
    private static final NoOpFieldNameValidator NO_OP_FIELD_NAME_VALIDATOR = new NoOpFieldNameValidator();
    private static final List<String> EXCEPTIONS = Arrays.asList("$db", "$ref", "$id");

    @Override
    public boolean validate(String fieldName) {
        return !fieldName.startsWith("$") || EXCEPTIONS.contains(fieldName);
    }

    @Override
    public String getValidationErrorMessage(String fieldName) {
        Assertions.assertFalse(this.validate(fieldName));
        return String.format("Field names in a replacement document can not start with '$' but '%s' does", fieldName);
    }

    @Override
    public FieldNameValidator getValidatorForField(String fieldName) {
        return NO_OP_FIELD_NAME_VALIDATOR;
    }
}

