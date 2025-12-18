/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.BsonReader;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonWriter;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DecoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.EncoderContext;
import cc.dreamcode.witch.libs.org.bson.codecs.RepresentationConfigurable;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecConfigurationException;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.DiscriminatorLookup;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.IdPropertyModelHolder;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.LazyMissingCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoCodecImpl;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoSpecializationHelper;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyCodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.TypeData;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.TypeParameterMap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class LazyPropertyModelCodec<T>
implements Codec<T> {
    private final PropertyModel<T> propertyModel;
    private final CodecRegistry registry;
    private final PropertyCodecRegistry propertyCodecRegistry;
    private final Lock codecLock = new ReentrantLock();
    private volatile Codec<T> codec;

    LazyPropertyModelCodec(PropertyModel<T> propertyModel, CodecRegistry registry, PropertyCodecRegistry propertyCodecRegistry) {
        this.propertyModel = propertyModel;
        this.registry = registry;
        this.propertyCodecRegistry = propertyCodecRegistry;
    }

    @Override
    public T decode(BsonReader reader, DecoderContext decoderContext) {
        return this.getPropertyModelCodec().decode(reader, decoderContext);
    }

    @Override
    public void encode(BsonWriter writer, T value, EncoderContext encoderContext) {
        this.getPropertyModelCodec().encode(writer, value, encoderContext);
    }

    @Override
    public Class<T> getEncoderClass() {
        return this.propertyModel.getTypeData().getType();
    }

    private Codec<T> getPropertyModelCodec() {
        Codec<T> codec = this.codec;
        if (codec == null) {
            this.codecLock.lock();
            try {
                codec = this.codec;
                if (codec == null) {
                    this.codec = codec = this.createCodec();
                }
            } finally {
                this.codecLock.unlock();
            }
        }
        return codec;
    }

    private Codec<T> createCodec() {
        Codec<T> localCodec = this.getCodecFromPropertyRegistry(this.propertyModel);
        if (localCodec instanceof PojoCodec) {
            PojoCodec pojoCodec = (PojoCodec)localCodec;
            ClassModel specialized = this.getSpecializedClassModel(pojoCodec.getClassModel(), this.propertyModel);
            localCodec = new PojoCodecImpl(specialized, this.registry, this.propertyCodecRegistry, pojoCodec.getDiscriminatorLookup());
        }
        return localCodec;
    }

    private Codec<T> getCodecFromPropertyRegistry(PropertyModel<T> propertyModel) {
        BsonType representation;
        Codec<T> localCodec;
        try {
            localCodec = this.propertyCodecRegistry.get(propertyModel.getTypeData());
        } catch (CodecConfigurationException e) {
            return new LazyMissingCodec<T>(propertyModel.getTypeData().getType(), e);
        }
        if (localCodec == null) {
            localCodec = new LazyMissingCodec<T>(propertyModel.getTypeData().getType(), new CodecConfigurationException("Unexpected missing codec for: " + propertyModel.getName()));
        }
        if ((representation = propertyModel.getBsonRepresentation()) != null) {
            if (localCodec instanceof RepresentationConfigurable) {
                return ((RepresentationConfigurable)((Object)localCodec)).withRepresentation(representation);
            }
            throw new CodecConfigurationException("Codec must implement RepresentationConfigurable to support BsonRepresentation");
        }
        return localCodec;
    }

    private <V> ClassModel<T> getSpecializedClassModel(ClassModel<T> clazzModel, PropertyModel<V> propertyModel) {
        boolean changeTheDiscriminator;
        boolean useDiscriminator = propertyModel.useDiscriminator() == null ? clazzModel.useDiscriminator() : propertyModel.useDiscriminator().booleanValue();
        boolean validDiscriminator = clazzModel.getDiscriminatorKey() != null && clazzModel.getDiscriminator() != null;
        boolean bl = changeTheDiscriminator = useDiscriminator != clazzModel.useDiscriminator() && validDiscriminator;
        if (propertyModel.getTypeData().getTypeParameters().isEmpty() && !changeTheDiscriminator) {
            return clazzModel;
        }
        ArrayList concretePropertyModels = new ArrayList(clazzModel.getPropertyModels());
        PropertyModel<?> concreteIdProperty = clazzModel.getIdPropertyModel();
        List<TypeData<?>> propertyTypeParameters = propertyModel.getTypeData().getTypeParameters();
        for (int i = 0; i < concretePropertyModels.size(); ++i) {
            PropertyModel<?> model = concretePropertyModels.get(i);
            String propertyName = model.getName();
            TypeParameterMap typeParameterMap = clazzModel.getPropertyNameToTypeParameterMap().get(propertyName);
            if (!typeParameterMap.hasTypeParameters()) continue;
            PropertyModel<?> concretePropertyModel = this.getSpecializedPropertyModel(model, propertyTypeParameters, typeParameterMap);
            concretePropertyModels.set(i, concretePropertyModel);
            if (concreteIdProperty == null || !concreteIdProperty.getName().equals(propertyName)) continue;
            concreteIdProperty = concretePropertyModel;
        }
        boolean discriminatorEnabled = changeTheDiscriminator ? propertyModel.useDiscriminator().booleanValue() : clazzModel.useDiscriminator();
        return new ClassModel<T>(clazzModel.getType(), clazzModel.getPropertyNameToTypeParameterMap(), clazzModel.getInstanceCreatorFactory(), discriminatorEnabled, clazzModel.getDiscriminatorKey(), clazzModel.getDiscriminator(), IdPropertyModelHolder.create(clazzModel, concreteIdProperty), concretePropertyModels);
    }

    private <V> PropertyModel<V> getSpecializedPropertyModel(PropertyModel<V> propertyModel, List<TypeData<?>> propertyTypeParameters, TypeParameterMap typeParameterMap) {
        TypeData<V> specializedPropertyType = PojoSpecializationHelper.specializeTypeData(propertyModel.getTypeData(), propertyTypeParameters, typeParameterMap);
        if (propertyModel.getTypeData().equals(specializedPropertyType)) {
            return propertyModel;
        }
        return new PropertyModel<V>(propertyModel.getName(), propertyModel.getReadName(), propertyModel.getWriteName(), specializedPropertyType, null, propertyModel.getPropertySerialization(), propertyModel.useDiscriminator(), propertyModel.getPropertyAccessor(), propertyModel.getError(), propertyModel.getBsonRepresentation());
    }

    static final class NeedSpecializationCodec<T>
    extends PojoCodec<T> {
        private final ClassModel<T> classModel;
        private final DiscriminatorLookup discriminatorLookup;

        NeedSpecializationCodec(ClassModel<T> classModel, DiscriminatorLookup discriminatorLookup) {
            this.classModel = classModel;
            this.discriminatorLookup = discriminatorLookup;
        }

        @Override
        public T decode(BsonReader reader, DecoderContext decoderContext) {
            throw this.exception();
        }

        @Override
        public void encode(BsonWriter writer, T value, EncoderContext encoderContext) {
            throw this.exception();
        }

        @Override
        public Class<T> getEncoderClass() {
            return this.classModel.getType();
        }

        private CodecConfigurationException exception() {
            return new CodecConfigurationException(String.format("%s contains generic types that have not been specialised.%nTop level classes with generic types are not supported by the PojoCodec.", this.classModel.getName()));
        }

        @Override
        ClassModel<T> getClassModel() {
            return this.classModel;
        }

        @Override
        DiscriminatorLookup getDiscriminatorLookup() {
            return this.discriminatorLookup;
        }
    }
}

