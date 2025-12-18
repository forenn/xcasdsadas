/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.validator;

import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;
import java.util.Map;

public class MappedFieldNameValidator
implements FieldNameValidator {
    private final FieldNameValidator defaultValidator;
    private final Map<String, FieldNameValidator> fieldNameToValidatorMap;

    public MappedFieldNameValidator(FieldNameValidator defaultValidator, Map<String, FieldNameValidator> fieldNameToValidatorMap) {
        this.defaultValidator = defaultValidator;
        this.fieldNameToValidatorMap = fieldNameToValidatorMap;
    }

    @Override
    public boolean validate(String fieldName) {
        return this.defaultValidator.validate(fieldName);
    }

    @Override
    public String getValidationErrorMessage(String fieldName) {
        return this.defaultValidator.getValidationErrorMessage(fieldName);
    }

    @Override
    public FieldNameValidator getValidatorForField(String fieldName) {
        if (this.fieldNameToValidatorMap.containsKey(fieldName)) {
            return this.fieldNameToValidatorMap.get(fieldName);
        }
        return this.defaultValidator;
    }
}

