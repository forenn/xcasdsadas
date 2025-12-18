/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.injector;

import cc.dreamcode.witch.libs.eu.okaeri.injector.Injectable;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.PostConstruct;
import cc.dreamcode.witch.libs.eu.okaeri.injector.exception.InjectorException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.NonNull;

public class OkaeriInjector
implements Injector {
    private final List<Injectable> injectables;
    private final boolean unsafe;

    public static OkaeriInjector create() {
        return OkaeriInjector.create(false);
    }

    public static OkaeriInjector create(boolean unsafe) {
        return OkaeriInjector.create(new CopyOnWriteArrayList<Injectable>(), unsafe);
    }

    public static OkaeriInjector create(@NonNull List<Injectable> injectables, boolean unsafe) {
        if (injectables == null) {
            throw new NullPointerException("injectables is marked non-null but is null");
        }
        return new OkaeriInjector(injectables, unsafe);
    }

    private static Object allocateInstance(@NonNull Class<?> clazz) throws Exception {
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        Class<?> unsafeClazz = Class.forName("sun.misc.Unsafe");
        Field theUnsafeField = unsafeClazz.getDeclaredField("theUnsafe");
        theUnsafeField.setAccessible(true);
        Object unsafeInstance = theUnsafeField.get(null);
        Method allocateInstance = unsafeClazz.getDeclaredMethod("allocateInstance", Class.class);
        return allocateInstance.invoke(unsafeInstance, clazz);
    }

    private static <T> T tryCreateInstance(@NonNull Class<T> clazz, boolean unsafe) {
        Object instance;
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        try {
            instance = clazz.newInstance();
        } catch (IllegalAccessException | InstantiationException exception0) {
            if (!unsafe) {
                throw new InjectorException("Cannot initialize new instance of " + clazz, exception0);
            }
            try {
                instance = OkaeriInjector.allocateInstance(clazz);
            } catch (Exception exception) {
                throw new InjectorException("Cannot (unsafe) initialize new instance of " + clazz, exception);
            }
        }
        return instance;
    }

    @Override
    public List<Injectable> all() {
        return Collections.unmodifiableList(this.injectables);
    }

    @Override
    public Stream<Injectable> stream() {
        return this.all().stream();
    }

    @Override
    public void removeIf(@NonNull Predicate<Injectable> filter) {
        if (filter == null) {
            throw new NullPointerException("filter is marked non-null but is null");
        }
        this.injectables.removeIf(filter);
    }

    @Override
    public <T> List<Injectable<T>> allOf(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        ArrayList data = new ArrayList();
        List found = this.injectables.stream().filter(injectable -> type.isAssignableFrom(injectable.getType())).collect(Collectors.toList());
        data.addAll(found);
        return Collections.unmodifiableList(data);
    }

    @Override
    public <T> Stream<Injectable<T>> streamInjectableOf(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.injectables.stream().filter(injectable -> type.isAssignableFrom(injectable.getType())).map(injectable -> injectable);
    }

    @Override
    public <T> Stream<T> streamOf(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.streamInjectableOf(type).map(Injectable::getObject);
    }

    @Override
    public <T> Injector registerInjectable(@NonNull String name, @NonNull T object, @NonNull Class<T> type) throws InjectorException {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        this.injectables.add(0, Injectable.of(name, object, type));
        return this;
    }

    @Override
    public <T> Optional<? extends Injectable<T>> getInjectableExact(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        Injectable value = this.injectables.stream().filter(injectable -> name.isEmpty() || name.equals(injectable.getName())).filter(injectable -> type.isAssignableFrom(injectable.getType())).findAny().orElse(null);
        return Optional.ofNullable(value);
    }

    @Override
    public <T> T createInstance(@NonNull Class<T> clazz) throws InjectorException {
        Object instance;
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        List injectableConstructors = Arrays.stream(clazz.getConstructors()).filter(constructor -> constructor.getAnnotation(Inject.class) != null).collect(Collectors.toList());
        if (injectableConstructors.isEmpty()) {
            instance = OkaeriInjector.tryCreateInstance(clazz, this.unsafe);
        } else if (injectableConstructors.size() == 1) {
            instance = this.invoke((Constructor)injectableConstructors.get(0));
        } else {
            throw new InjectorException("Type should not have multiple constructors annotated with @Inject: " + clazz);
        }
        this.injectFields(instance);
        this.invokePostConstructs(instance);
        return instance;
    }

    @Override
    public <T> T invokePostConstructs(@NonNull T instance) throws InjectorException {
        if (instance == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        Arrays.stream(instance.getClass().getDeclaredMethods()).filter(method -> method.getAnnotation(PostConstruct.class) != null).sorted(Comparator.comparingInt(method -> method.getAnnotation(PostConstruct.class).order())).forEach(method -> {
            try {
                Object result = this.invoke(instance, (Method)method);
                if (result != null) {
                    this.registerInjectable(method.getName(), result);
                }
            } catch (InjectorException exception) {
                throw new InjectorException("Failed to invoke @PostConstruct for instance of " + instance.getClass(), exception);
            }
        });
        return instance;
    }

    @Override
    public <T> T injectFields(@NonNull T instance) {
        Field[] fields;
        if (instance == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        Class<?> clazz = instance.getClass();
        for (Field field : fields = clazz.getDeclaredFields()) {
            Optional<Injectable<?>> injectableOptional;
            Inject inject = field.getAnnotation(Inject.class);
            if (inject == null) continue;
            String name = inject.value();
            if (name.isEmpty()) {
                name = field.getName();
                injectableOptional = this.getInjectable(name, field.getType());
            } else {
                injectableOptional = this.getInjectableExact(name, field.getType());
            }
            if (!injectableOptional.isPresent()) {
                throw new InjectorException("cannot resolve " + inject + " " + field.getType() + " [" + field.getName() + "] in instance of " + clazz);
            }
            Injectable<?> injectable = injectableOptional.get();
            field.setAccessible(true);
            try {
                field.set(instance, injectable.getObject());
            } catch (IllegalAccessException exception) {
                throw new InjectorException("cannot inject " + injectable + " to instance of " + clazz, exception);
            }
        }
        return instance;
    }

    @Override
    public Object invoke(@NonNull Constructor constructor) throws InjectorException {
        if (constructor == null) {
            throw new NullPointerException("constructor is marked non-null but is null");
        }
        constructor.setAccessible(true);
        Object[] call = this.fillParameters(constructor.getParameters(), true);
        try {
            return constructor.newInstance(call);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException exception) {
            throw new InjectorException("Error invoking " + constructor, exception);
        }
    }

    @Override
    public Object invoke(@NonNull Object object, @NonNull Method method) throws InjectorException {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (method == null) {
            throw new NullPointerException("method is marked non-null but is null");
        }
        method.setAccessible(true);
        Object[] call = this.fillParameters(method.getParameters(), true);
        try {
            return method.invoke(object, call);
        } catch (Exception exception) {
            throw new InjectorException("Error invoking " + method, exception);
        }
    }

    @Override
    public Object[] fillParameters(@NonNull Parameter[] parameters, boolean force) throws InjectorException {
        if (parameters == null) {
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        Object[] call = new Object[parameters.length];
        for (int i = 0; i < parameters.length; ++i) {
            Parameter param = parameters[i];
            Class<?> paramType = param.getType();
            String name = param.getAnnotation(Inject.class) != null ? param.getAnnotation(Inject.class).value() : "";
            Optional<Injectable<?>> injectable = this.getInjectable(name, paramType);
            if (!injectable.isPresent()) {
                if (!force) continue;
                throw new InjectorException("Cannot fill parameters, no injectable of type " + paramType + " [" + name + "] found");
            }
            call[i] = paramType.cast(injectable.get().getObject());
        }
        return call;
    }

    private OkaeriInjector(List<Injectable> injectables, boolean unsafe) {
        this.injectables = injectables;
        this.unsafe = unsafe;
    }
}

