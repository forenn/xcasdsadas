/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentMethodResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.RawObjectResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import lombok.Generated;
import lombok.NonNull;

public final class ComponentService {
    private final Injector injector;
    private final List<ComponentClassResolver> classResolvers = new ArrayList<ComponentClassResolver>();
    private final List<ComponentMethodResolver> methodResolvers = new ArrayList<ComponentMethodResolver>();
    private final ComponentClassResolver defaultClassResolver;
    private boolean debug = true;

    public ComponentService(Injector injector) {
        this.injector = injector;
        this.defaultClassResolver = injector.createInstance(RawObjectResolver.class);
    }

    public void registerResolver(@NonNull Class<? extends ComponentClassResolver> classResolver) {
        if (classResolver == null) {
            throw new NullPointerException("classResolver is marked non-null but is null");
        }
        this.classResolvers.removeIf(componentClassResolver -> classResolver.isAssignableFrom(componentClassResolver.getClass()));
        ComponentClassResolver componentClassResolver2 = this.injector.createInstance(classResolver);
        this.classResolvers.add(componentClassResolver2);
    }

    public void registerMethodResolver(@NonNull Class<? extends ComponentMethodResolver> methodResolver) {
        if (methodResolver == null) {
            throw new NullPointerException("methodResolver is marked non-null but is null");
        }
        this.methodResolvers.removeIf(componentMethodResolver -> methodResolver.isAssignableFrom(componentMethodResolver.getClass()));
        ComponentMethodResolver componentMethodResolver2 = this.injector.createInstance(methodResolver);
        this.methodResolvers.add(componentMethodResolver2);
    }

    public <T> void registerComponent(@NonNull Class<T> componentClass, Consumer<T> consumer) {
        if (componentClass == null) {
            throw new NullPointerException("componentClass is marked non-null but is null");
        }
        AtomicReference<ComponentClassResolver> reference = new AtomicReference<ComponentClassResolver>(this.defaultClassResolver);
        for (ComponentClassResolver classResolver : this.classResolvers) {
            if (!classResolver.isAssignableFrom(componentClass)) continue;
            reference.set(classResolver);
        }
        Object t = reference.get().register(this.injector, componentClass, this.debug);
        if (consumer != null) {
            consumer.accept(t);
        }
        for (Method declaredMethod : componentClass.getDeclaredMethods()) {
            for (Annotation annotation : declaredMethod.getAnnotations()) {
                Class<?> annotationClass = annotation.getClass();
                this.methodResolvers.stream().filter(resolver -> resolver.isAssignableFrom(annotationClass)).forEach(resolver -> resolver.register(this.injector, annotation, declaredMethod, t, this.debug));
            }
        }
    }

    public void registerComponent(@NonNull Class<?> componentClass) {
        if (componentClass == null) {
            throw new NullPointerException("componentClass is marked non-null but is null");
        }
        this.registerComponent(componentClass, null);
    }

    public void registerExtension(@NonNull ComponentExtension componentExtension) {
        if (componentExtension == null) {
            throw new NullPointerException("componentExtension is marked non-null but is null");
        }
        componentExtension.register(this);
    }

    public void registerExtension(@NonNull Class<? extends ComponentExtension> extensionClass) {
        if (extensionClass == null) {
            throw new NullPointerException("extensionClass is marked non-null but is null");
        }
        ComponentExtension componentExtension = this.injector.createInstance(extensionClass);
        this.registerExtension(componentExtension);
    }

    @Generated
    public boolean isDebug() {
        return this.debug;
    }

    @Generated
    public void setDebug(boolean debug) {
        this.debug = debug;
    }
}

