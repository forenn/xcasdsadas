/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecConfigurationException;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModelBuilder;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.Convention;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.FieldPropertyAccessor;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyAccessorImpl;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyMetadata;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyModelBuilder;
import java.lang.reflect.Modifier;

final class ConventionSetPrivateFieldImpl
implements Convention {
    ConventionSetPrivateFieldImpl() {
    }

    @Override
    public void apply(ClassModelBuilder<?> classModelBuilder) {
        for (PropertyModelBuilder<?> propertyModelBuilder : classModelBuilder.getPropertyModelBuilders()) {
            if (!(propertyModelBuilder.getPropertyAccessor() instanceof PropertyAccessorImpl)) {
                throw new CodecConfigurationException(String.format("The SET_PRIVATE_FIELDS_CONVENTION is not compatible with propertyModelBuilder instance that have custom implementations of org.bson.codecs.pojo.PropertyAccessor: %s", propertyModelBuilder.getPropertyAccessor().getClass().getName()));
            }
            PropertyAccessorImpl defaultAccessor = (PropertyAccessorImpl)propertyModelBuilder.getPropertyAccessor();
            PropertyMetadata propertyMetaData = defaultAccessor.getPropertyMetadata();
            if (propertyMetaData.isDeserializable() || propertyMetaData.getField() == null || !Modifier.isPrivate(propertyMetaData.getField().getModifiers())) continue;
            this.setPropertyAccessor(propertyModelBuilder);
        }
    }

    private <T> void setPropertyAccessor(PropertyModelBuilder<T> propertyModelBuilder) {
        propertyModelBuilder.propertyAccessor(new FieldPropertyAccessor((PropertyAccessorImpl)propertyModelBuilder.getPropertyAccessor()));
    }
}

