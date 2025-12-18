/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  java.lang.Record
 *  java.lang.reflect.RecordComponent
 */
package cc.dreamcode.witch.libs.org.bson.codecs.record;

import cc.dreamcode.witch.libs.org.bson.BsonInvalidOperationException;
import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.RepresentationConfigurable;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecConfigurationException;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonCreator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonDiscriminator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonExtraElements;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonId;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonIgnore;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonProperty;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonRepresentation;
import cc.dreamcode.witch.libs.org.bson.diagnostics.Logger;
import cc.dreamcode.witch.libs.org.bson.diagnostics.Loggers;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.RecordComponent;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

final class RecordCodec<T extends Record>
implements Codec<T> {
    private static final Logger LOGGER = Loggers.getLogger("RecordCodec");
    private final Class<T> clazz;
    private final Constructor<?> canonicalConstructor;
    private final List<ComponentModel> componentModels;
    private final ComponentModel componentModelForId;
    private final Map<String, ComponentModel> fieldNameToComponentModel;

    RecordCodec(Class<T> clazz, List<Type> types, CodecRegistry codecRegistry) {
        if (types.size() != clazz.getTypeParameters().length) {
            throw new CodecConfigurationException("Unexpected number of type parameters for record class " + clazz);
        }
        this.clazz = Assertions.notNull("class", clazz);
        this.canonicalConstructor = Assertions.notNull("canonicalConstructor", RecordCodec.getCanonicalConstructor(clazz));
        this.componentModels = RecordCodec.getComponentModels(clazz, codecRegistry, types);
        this.fieldNameToComponentModel = this.componentModels.stream().collect(Collectors.toMap(ComponentModel::getFieldName, Function.identity()));
        this.componentModelForId = RecordCodec.getComponentModelForId(clazz, this.componentModels);
    }

    @Override
    public T decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readStartDocument();
        Object[] constructorArguments = new Object[this.componentModels.size()];
        while (reader.readBsonType() != BsonType.END_OF_DOCUMENT) {
            String fieldName = reader.readName();
            ComponentModel componentModel = this.fieldNameToComponentModel.get(fieldName);
            if (componentModel == null) {
                reader.skipValue();
                if (!LOGGER.isTraceEnabled()) continue;
                LOGGER.trace(String.format("Found property not present in the ClassModel: %s", fieldName));
                continue;
            }
            if (reader.getCurrentBsonType() == BsonType.NULL) {
                if (!componentModel.isNullable) {
                    throw new BsonInvalidOperationException(String.format("Null value on primitive field: %s", componentModel.fieldName));
                }
                reader.readNull();
                continue;
            }
            constructorArguments[componentModel.index] = decoderContext.decodeWithChildContext(componentModel.codec, reader);
        }
        reader.readEndDocument();
        try {
            return (T)((Record)this.canonicalConstructor.newInstance(constructorArguments));
        } catch (ReflectiveOperationException e) {
            throw new CodecConfigurationException(String.format("Unable to invoke canonical constructor of record class %s", this.clazz.getName()), e);
        }
    }

    @Override
    public void encode(BsonWriter writer, T record, EncoderContext encoderContext) {
        writer.writeStartDocument();
        if (this.componentModelForId != null) {
            this.writeComponent(writer, record, this.componentModelForId);
        }
        for (ComponentModel componentModel : this.componentModels) {
            if (componentModel == this.componentModelForId) continue;
            this.writeComponent(writer, record, componentModel);
        }
        writer.writeEndDocument();
    }

    @Override
    public Class<T> getEncoderClass() {
        return this.clazz;
    }

    private void writeComponent(BsonWriter writer, T record, ComponentModel componentModel) {
        try {
            Object componentValue = componentModel.getValue((Record)record);
            if (componentValue != null) {
                writer.writeName(componentModel.getFieldName());
                componentModel.codec.encode(writer, componentValue, EncoderContext.builder().build());
            }
        } catch (ReflectiveOperationException e) {
            throw new CodecConfigurationException(String.format("Unable to access value of component %s for record %s", componentModel.getComponentName(), this.clazz.getName()), e);
        }
    }

    private static <T> List<ComponentModel> getComponentModels(Class<T> clazz, CodecRegistry codecRegistry, List<Type> typeParameters) {
        RecordComponent[] recordComponents = clazz.getRecordComponents();
        ArrayList<ComponentModel> componentModels = new ArrayList<ComponentModel>(recordComponents.length);
        for (int i = 0; i < recordComponents.length; ++i) {
            componentModels.add(new ComponentModel(typeParameters, recordComponents[i], codecRegistry, i));
        }
        return componentModels;
    }

    @Nullable
    private static <T> ComponentModel getComponentModelForId(Class<T> clazz, List<ComponentModel> componentModels) {
        List componentModelsForId = componentModels.stream().filter(componentModel -> componentModel.getFieldName().equals("_id")).toList();
        if (componentModelsForId.size() > 1) {
            throw new CodecConfigurationException(String.format("Record %s has more than one _id component", clazz.getName()));
        }
        return componentModelsForId.stream().findFirst().orElse(null);
    }

    private static <T> Constructor<?> getCanonicalConstructor(Class<T> clazz) {
        try {
            return clazz.getDeclaredConstructor((Class[])Arrays.stream(clazz.getRecordComponents()).map(RecordComponent::getType).toArray(Class[]::new));
        } catch (NoSuchMethodException e) {
            throw new AssertionError((Object)String.format("Could not find canonical constructor for record %s", clazz.getName()));
        }
    }

    private static Class<?> toWrapper(Class<?> clazz) {
        if (clazz == Integer.TYPE) {
            return Integer.class;
        }
        if (clazz == Long.TYPE) {
            return Long.class;
        }
        if (clazz == Boolean.TYPE) {
            return Boolean.class;
        }
        if (clazz == Byte.TYPE) {
            return Byte.class;
        }
        if (clazz == Character.TYPE) {
            return Character.class;
        }
        if (clazz == Float.TYPE) {
            return Float.class;
        }
        if (clazz == Double.TYPE) {
            return Double.class;
        }
        if (clazz == Short.TYPE) {
            return Short.class;
        }
        return clazz;
    }

    private static final class ComponentModel {
        private final RecordComponent component;
        private final Codec<?> codec;
        private final int index;
        private final String fieldName;
        private final boolean isNullable;

        private ComponentModel(List<Type> typeParameters, RecordComponent component, CodecRegistry codecRegistry, int index) {
            ComponentModel.validateAnnotations(component, index);
            this.component = component;
            this.codec = ComponentModel.computeCodec(typeParameters, component, codecRegistry);
            this.index = index;
            this.fieldName = ComponentModel.computeFieldName(component);
            this.isNullable = !component.getType().isPrimitive();
        }

        String getComponentName() {
            return this.component.getName();
        }

        String getFieldName() {
            return this.fieldName;
        }

        Object getValue(Record record) throws InvocationTargetException, IllegalAccessException {
            return this.component.getAccessor().invoke(record, new Object[0]);
        }

        private static Codec<?> computeCodec(List<Type> typeParameters, RecordComponent component, CodecRegistry codecRegistry) {
            Codec<?> codec;
            Class<?> rawType = RecordCodec.toWrapper(ComponentModel.resolveComponentType(typeParameters, component));
            Type type = component.getGenericType();
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType)type;
                codec = codecRegistry.get(rawType, ComponentModel.resolveActualTypeArguments(typeParameters, component.getDeclaringRecord(), parameterizedType));
            } else {
                codec = codecRegistry.get(rawType);
            }
            Codec<Object> codec2 = codec;
            BsonType bsonRepresentationType = null;
            if (ComponentModel.isAnnotationPresentOnField(component, BsonRepresentation.class)) {
                bsonRepresentationType = ComponentModel.getAnnotationOnField(component, BsonRepresentation.class).value();
            }
            if (bsonRepresentationType != null) {
                if (codec2 instanceof RepresentationConfigurable) {
                    RepresentationConfigurable representationConfigurable = (RepresentationConfigurable)((Object)codec2);
                    codec2 = representationConfigurable.withRepresentation(bsonRepresentationType);
                } else {
                    throw new CodecConfigurationException(String.format("Codec for %s must implement RepresentationConfigurable to support BsonRepresentation", codec2.getEncoderClass()));
                }
            }
            return codec2;
        }

        private static Class<?> resolveComponentType(List<Type> typeParameters, RecordComponent component) {
            Class clazz;
            Type resolvedType = ComponentModel.resolveType(component.getGenericType(), typeParameters, component.getDeclaringRecord());
            return resolvedType instanceof Class ? (clazz = (Class)resolvedType) : component.getType();
        }

        private static List<Type> resolveActualTypeArguments(List<Type> typeParameters, Class<?> recordClass, ParameterizedType parameterizedType) {
            return Arrays.stream(parameterizedType.getActualTypeArguments()).map(type -> ComponentModel.resolveType(type, typeParameters, recordClass)).toList();
        }

        private static Type resolveType(Type type, List<Type> typeParameters, Class<?> recordClass) {
            Type type2;
            if (type instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable)type;
                type2 = typeParameters.get(ComponentModel.getIndexOfTypeParameter(typeVariable.getName(), recordClass));
            } else {
                type2 = type;
            }
            return type2;
        }

        private static int getIndexOfTypeParameter(String typeParameterName, Class<?> recordClass) {
            TypeVariable<Class<?>>[] typeParameters = recordClass.getTypeParameters();
            for (int i = 0; i < typeParameters.length; ++i) {
                if (!typeParameters[i].getName().equals(typeParameterName)) continue;
                return i;
            }
            throw new CodecConfigurationException(String.format("Could not find type parameter on record %s with name %s", recordClass.getName(), typeParameterName));
        }

        private static String computeFieldName(RecordComponent component) {
            if (ComponentModel.isAnnotationPresentOnField(component, BsonId.class)) {
                return "_id";
            }
            if (ComponentModel.isAnnotationPresentOnField(component, BsonProperty.class)) {
                return ComponentModel.getAnnotationOnField(component, BsonProperty.class).value();
            }
            return component.getName();
        }

        private static <T extends Annotation> boolean isAnnotationPresentOnField(RecordComponent component, Class<T> annotation) {
            try {
                return component.getDeclaringRecord().getDeclaredField(component.getName()).isAnnotationPresent(annotation);
            } catch (NoSuchFieldException e) {
                throw new AssertionError(String.format("Unexpectedly missing the declared field for record component %s", component), e);
            }
        }

        private static <T extends Annotation> boolean isAnnotationPresentOnCanonicalConstructorParameter(RecordComponent component, int index, Class<T> annotation) {
            return RecordCodec.getCanonicalConstructor(component.getDeclaringRecord()).getParameters()[index].isAnnotationPresent(annotation);
        }

        private static <T extends Annotation> T getAnnotationOnField(RecordComponent component, Class<T> annotation) {
            try {
                return component.getDeclaringRecord().getDeclaredField(component.getName()).getAnnotation(annotation);
            } catch (NoSuchFieldException e) {
                throw new AssertionError(String.format("Unexpectedly missing the declared field for recordComponent %s", component), e);
            }
        }

        private static void validateAnnotations(RecordComponent component, int index) {
            ComponentModel.validateAnnotationNotPresentOnType(component.getDeclaringRecord(), BsonDiscriminator.class);
            ComponentModel.validateAnnotationNotPresentOnConstructor(component.getDeclaringRecord(), BsonCreator.class);
            ComponentModel.validateAnnotationNotPresentOnMethod(component.getDeclaringRecord(), BsonCreator.class);
            ComponentModel.validateAnnotationNotPresentOnFieldOrAccessor(component, BsonIgnore.class);
            ComponentModel.validateAnnotationNotPresentOnFieldOrAccessor(component, BsonExtraElements.class);
            ComponentModel.validateAnnotationOnlyOnField(component, index, BsonId.class);
            ComponentModel.validateAnnotationOnlyOnField(component, index, BsonProperty.class);
            ComponentModel.validateAnnotationOnlyOnField(component, index, BsonRepresentation.class);
        }

        private static <T extends Annotation> void validateAnnotationNotPresentOnType(Class<?> clazz, Class<T> annotation) {
            if (clazz.isAnnotationPresent(annotation)) {
                throw new CodecConfigurationException(String.format("Annotation '%s' not supported on records, but found on '%s'", annotation, clazz.getName()));
            }
        }

        private static <T extends Annotation> void validateAnnotationNotPresentOnConstructor(Class<?> clazz, Class<T> annotation) {
            for (Constructor<?> constructor : clazz.getConstructors()) {
                if (!constructor.isAnnotationPresent(annotation)) continue;
                throw new CodecConfigurationException(String.format("Annotation '%s' not supported on record constructors, but found on constructor of '%s'", annotation, clazz.getName()));
            }
        }

        private static <T extends Annotation> void validateAnnotationNotPresentOnMethod(Class<?> clazz, Class<T> annotation) {
            for (Method method : clazz.getMethods()) {
                if (!method.isAnnotationPresent(annotation)) continue;
                throw new CodecConfigurationException(String.format("Annotation '%s' not supported on methods, but found on method '%s' of '%s'", annotation, method.getName(), clazz.getName()));
            }
        }

        private static <T extends Annotation> void validateAnnotationNotPresentOnFieldOrAccessor(RecordComponent component, Class<T> annotation) {
            if (ComponentModel.isAnnotationPresentOnField(component, annotation)) {
                throw new CodecConfigurationException(String.format("Annotation '%s' is not supported on records, but found on component '%s' of record '%s'", annotation.getName(), component, component.getDeclaringRecord()));
            }
            if (component.getAccessor().isAnnotationPresent(annotation)) {
                throw new CodecConfigurationException(String.format("Annotation '%s' is not supported on records, but found on accessor for component '%s' of record '%s'", annotation.getName(), component, component.getDeclaringRecord()));
            }
        }

        private static <T extends Annotation> void validateAnnotationOnlyOnField(RecordComponent component, int index, Class<T> annotation) {
            if (!ComponentModel.isAnnotationPresentOnField(component, annotation)) {
                if (component.getAccessor().isAnnotationPresent(annotation)) {
                    throw new CodecConfigurationException(String.format("Annotation %s present on accessor but not component '%s' of record '%s'", annotation.getName(), component, component.getDeclaringRecord()));
                }
                if (ComponentModel.isAnnotationPresentOnCanonicalConstructorParameter(component, index, annotation)) {
                    throw new CodecConfigurationException(String.format("Annotation %s present on canonical constructor parameter but not component '%s' of record '%s'", annotation.getName(), component, component.getDeclaringRecord()));
                }
            }
        }
    }
}

