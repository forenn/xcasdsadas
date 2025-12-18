/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.AutomaticPojoCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.ClassModelBuilder;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.Convention;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.DiscriminatorLookup;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.LazyPropertyModelCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PojoCodecImpl;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyCodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.PropertyModel;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.TypeParameterMap;
import cc.dreamcode.witch.libs.org.bson.diagnostics.Logger;
import cc.dreamcode.witch.libs.org.bson.diagnostics.Loggers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PojoCodecProvider
implements CodecProvider {
    static final Logger LOGGER = Loggers.getLogger("codecs.pojo");
    private final boolean automatic;
    private final Map<Class<?>, ClassModel<?>> classModels;
    private final Set<String> packages;
    private final List<Convention> conventions;
    private final DiscriminatorLookup discriminatorLookup;
    private final List<PropertyCodecProvider> propertyCodecProviders;

    private PojoCodecProvider(boolean automatic, Map<Class<?>, ClassModel<?>> classModels, Set<String> packages, List<Convention> conventions, List<PropertyCodecProvider> propertyCodecProviders) {
        this.automatic = automatic;
        this.classModels = classModels;
        this.packages = packages;
        this.conventions = conventions;
        this.discriminatorLookup = new DiscriminatorLookup(classModels, packages);
        this.propertyCodecProviders = propertyCodecProviders;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.createCodec(clazz, registry);
    }

    private <T> PojoCodec<T> createCodec(Class<T> clazz, CodecRegistry registry) {
        ClassModel<Object> classModel = this.classModels.get(clazz);
        if (classModel != null) {
            return PojoCodecProvider.createCodec(classModel, registry, this.propertyCodecProviders, this.discriminatorLookup);
        }
        if (this.automatic || clazz.getPackage() != null && this.packages.contains(clazz.getPackage().getName())) {
            try {
                classModel = PojoCodecProvider.createClassModel(clazz, this.conventions);
                if (clazz.isInterface() || !classModel.getPropertyModels().isEmpty()) {
                    this.discriminatorLookup.addClassModel(classModel);
                    return new AutomaticPojoCodec<Object>(PojoCodecProvider.createCodec(classModel, registry, this.propertyCodecProviders, this.discriminatorLookup));
                }
            } catch (Exception e) {
                LOGGER.warn(String.format("Cannot use '%s' with the PojoCodec.", clazz.getSimpleName()), e);
                return null;
            }
        }
        return null;
    }

    private static <T> PojoCodec<T> createCodec(ClassModel<T> classModel, CodecRegistry codecRegistry, List<PropertyCodecProvider> propertyCodecProviders, DiscriminatorLookup discriminatorLookup) {
        return PojoCodecProvider.shouldSpecialize(classModel) ? new PojoCodecImpl<T>(classModel, codecRegistry, propertyCodecProviders, discriminatorLookup) : new LazyPropertyModelCodec.NeedSpecializationCodec<T>(classModel, discriminatorLookup);
    }

    private static <T> ClassModel<T> createClassModel(Class<T> clazz, List<Convention> conventions) {
        ClassModelBuilder<T> builder = ClassModel.builder(clazz);
        if (conventions != null) {
            builder.conventions(conventions);
        }
        return builder.build();
    }

    private static boolean shouldSpecialize(ClassModel<?> classModel) {
        if (!classModel.hasTypeParameters()) {
            return true;
        }
        for (Map.Entry<String, TypeParameterMap> entry : classModel.getPropertyNameToTypeParameterMap().entrySet()) {
            TypeParameterMap typeParameterMap = entry.getValue();
            PropertyModel<?> propertyModel = classModel.getPropertyModel(entry.getKey());
            if (!typeParameterMap.hasTypeParameters() || propertyModel != null && propertyModel.getCodec() != null) continue;
            return false;
        }
        return true;
    }

    public static final class Builder {
        private final Set<String> packages = new HashSet<String>();
        private final Map<Class<?>, ClassModel<?>> classModels = new HashMap();
        private final List<Class<?>> clazzes = new ArrayList();
        private List<Convention> conventions = null;
        private final List<PropertyCodecProvider> propertyCodecProviders = new ArrayList<PropertyCodecProvider>();
        private boolean automatic;

        public PojoCodecProvider build() {
            List<Convention> immutableConventions = this.conventions != null ? Collections.unmodifiableList(new ArrayList<Convention>(this.conventions)) : null;
            for (Class<?> clazz : this.clazzes) {
                if (this.classModels.containsKey(clazz)) continue;
                this.register(PojoCodecProvider.createClassModel(clazz, immutableConventions));
            }
            return new PojoCodecProvider(this.automatic, this.classModels, this.packages, immutableConventions, this.propertyCodecProviders);
        }

        public Builder automatic(boolean automatic) {
            this.automatic = automatic;
            return this;
        }

        public Builder conventions(List<Convention> conventions) {
            this.conventions = Assertions.notNull("conventions", conventions);
            return this;
        }

        public Builder register(Class<?> ... classes) {
            this.clazzes.addAll(Arrays.asList(classes));
            return this;
        }

        public Builder register(ClassModel<?> ... classModels) {
            Assertions.notNull("classModels", classModels);
            for (ClassModel<?> classModel : classModels) {
                this.classModels.put(classModel.getType(), classModel);
            }
            return this;
        }

        public Builder register(String ... packageNames) {
            this.packages.addAll(Arrays.asList(Assertions.notNull("packageNames", packageNames)));
            return this;
        }

        public Builder register(PropertyCodecProvider ... providers) {
            this.propertyCodecProviders.addAll(Arrays.asList(Assertions.notNull("providers", providers)));
            return this;
        }

        private Builder() {
        }
    }
}

