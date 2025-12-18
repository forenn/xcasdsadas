/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.injector;

import cc.dreamcode.witch.libs.eu.okaeri.injector.Injectable;
import cc.dreamcode.witch.libs.eu.okaeri.injector.exception.InjectorException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import lombok.NonNull;

public interface Injector {
    public <T> Injector registerInjectable(@NonNull String var1, @NonNull T var2, @NonNull Class<T> var3) throws InjectorException;

    public List<Injectable> all();

    public Stream<Injectable> stream();

    public void removeIf(@NonNull Predicate<Injectable> var1);

    public <T> List<Injectable<T>> allOf(@NonNull Class<T> var1);

    public <T> Stream<Injectable<T>> streamInjectableOf(@NonNull Class<T> var1);

    public <T> Stream<T> streamOf(@NonNull Class<T> var1);

    default public <T> Injector registerInjectable(@NonNull T object) throws InjectorException {
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        Class<?> objectClazz = object.getClass();
        return this.registerInjectable("", object, objectClazz);
    }

    default public <T> Injector registerInjectable(@NonNull String name, @NonNull T object) throws InjectorException {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        Class<?> objectClazz = object.getClass();
        return this.registerInjectable(name, object, objectClazz);
    }

    default public <T> Injector registerExclusive(@NonNull String name, @NonNull T object) throws InjectorException {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        Class<?> type = object.getClass();
        this.removeIf(injectable -> name.equals(injectable.getName()) && (type.isAssignableFrom(injectable.getType()) || injectable.getType().isAssignableFrom(type)));
        return this.registerInjectable(name, object, type);
    }

    default public <T> Injector registerExclusive(@NonNull String name, @NonNull T object, @NonNull Class<T> type) throws InjectorException {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("object is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        this.removeIf(injectable -> name.equals(injectable.getName()) && type.isAssignableFrom(injectable.getType()));
        return this.registerInjectable(name, object, type);
    }

    default public <T> Optional<? extends Injectable<T>> getInjectable(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        Injectable value = this.getInjectableExact(name, type).orElse(null);
        if (value == null && !"".equals(name)) {
            return this.getInjectableExact("", type);
        }
        return Optional.ofNullable(value);
    }

    default public <T> Optional<T> get(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.getInjectable(name, type).map(Injectable::getObject);
    }

    default public <T> T getOrThrow(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.get(name, type).orElseThrow(() -> new InjectorException("no injectable for " + name + " of type " + type));
    }

    public <T> Optional<? extends Injectable<T>> getInjectableExact(@NonNull String var1, @NonNull Class<T> var2);

    default public <T> Optional<T> getExact(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.getInjectableExact(name, type).map(Injectable::getObject);
    }

    default public <T> T getExactOrThrow(@NonNull String name, @NonNull Class<T> type) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.getExact(name, type).orElseThrow(() -> new InjectorException("no exact injectable for " + name + " of type " + type));
    }

    public <T> T createInstance(@NonNull Class<T> var1) throws InjectorException;

    public <T> T injectFields(@NonNull T var1) throws InjectorException;

    public <T> T invokePostConstructs(@NonNull T var1) throws InjectorException;

    public Object invoke(@NonNull Constructor var1) throws InjectorException;

    public Object invoke(@NonNull Object var1, @NonNull Method var2) throws InjectorException;

    public Object[] fillParameters(@NonNull Parameter[] var1, boolean var2) throws InjectorException;
}

