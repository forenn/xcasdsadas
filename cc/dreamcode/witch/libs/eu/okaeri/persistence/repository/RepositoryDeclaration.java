/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence.repository;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceCollection;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistenceEntity;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.PersistencePath;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.Document;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.DefaultDocumentRepository;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.DocumentRepository;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.RepositoryMethodCaller;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation.DocumentPath;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.NonNull;

public class RepositoryDeclaration<T extends DocumentRepository> {
    private final Class<T> type;
    private final Map<Method, RepositoryMethodCaller> methods;
    private final Class<?> pathType;
    private final Class<? extends Document> entityType;

    public static <A extends DocumentRepository> RepositoryDeclaration<A> of(@NonNull Class<A> clazz) {
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        HashMap<Method, RepositoryMethodCaller> methods = new HashMap<Method, RepositoryMethodCaller>();
        Type[] types = ((ParameterizedType)clazz.getGenericInterfaces()[0]).getActualTypeArguments();
        Class pathType = (Class)types[0];
        Class entityType = (Class)types[1];
        for (Method method : clazz.getDeclaredMethods()) {
            DocumentPath property = method.getAnnotation(DocumentPath.class);
            if (property == null) continue;
            if (method.getParameterCount() != 1) {
                throw new RuntimeException("Methods using @DocumentPath must have a single argument: " + method);
            }
            PersistencePath path = PersistencePath.parse(property.value(), ".");
            Class<?> insideType = RepositoryDeclaration.getInsideType(method);
            if (method.getReturnType() == Optional.class) {
                if (insideType == PersistenceEntity.class) {
                    methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).findFirst().map(entity -> entity.into(entityType)));
                    continue;
                }
                methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).findFirst().map(entity -> entity.into(entityType)).map(PersistenceEntity::getValue));
                continue;
            }
            if (method.getReturnType() == Stream.class) {
                if (insideType == PersistenceEntity.class) {
                    methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)));
                    continue;
                }
                methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)).map(PersistenceEntity::getValue));
                continue;
            }
            if (method.getReturnType() == List.class || method.getReturnType() == Collection.class) {
                if (insideType == PersistenceEntity.class) {
                    methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)).collect(Collectors.toList()));
                    continue;
                }
                methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)).map(PersistenceEntity::getValue).collect(Collectors.toList()));
                continue;
            }
            if (method.getReturnType() != Set.class) continue;
            if (insideType == PersistenceEntity.class) {
                methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)).collect(Collectors.toSet()));
                continue;
            }
            methods.put(method, (persistence, collection, args) -> persistence.readByProperty(collection, path, args[0]).map(entity -> entity.into(entityType)).map(PersistenceEntity::getValue).collect(Collectors.toSet()));
        }
        return new RepositoryDeclaration<A>(clazz, methods, pathType, entityType);
    }

    private static Class<?> getInsideType(Method method) {
        ParameterizedType genericReturnType = (ParameterizedType)method.getGenericReturnType();
        Type actualTypeArgument = genericReturnType.getActualTypeArguments()[0];
        if (actualTypeArgument instanceof Class) {
            return (Class)actualTypeArgument;
        }
        if (actualTypeArgument instanceof ParameterizedType) {
            return (Class)((ParameterizedType)actualTypeArgument).getRawType();
        }
        throw new IllegalArgumentException("cannot resolve inside type of " + method);
    }

    public T newProxy(@NonNull DocumentPersistence persistence, @NonNull PersistenceCollection collection, @NonNull ClassLoader classLoader) {
        if (persistence == null) {
            throw new NullPointerException("persistence is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("collection is marked non-null but is null");
        }
        if (classLoader == null) {
            throw new NullPointerException("classLoader is marked non-null but is null");
        }
        DefaultDocumentRepository<? extends Document> defaultRepository = new DefaultDocumentRepository<Document>(persistence, collection, this.entityType);
        HashMap defaultRepositoryMethods = new HashMap();
        return (T)((DocumentRepository)Proxy.newProxyInstance(classLoader, new Class[]{this.type}, (proxy, method, args) -> {
            Class<?> dClass = method.getDeclaringClass();
            if (method.isDefault()) {
                try {
                    MethodType methodType = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                    return MethodHandles.lookup().findSpecial(dClass, method.getName(), methodType, dClass).bindTo(proxy).invokeWithArguments(args);
                } catch (IllegalAccessException methodType) {
                    Constructor constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
                    constructor.setAccessible(true);
                    return ((MethodHandles.Lookup)constructor.newInstance(dClass)).in(dClass).unreflectSpecial(method, dClass).bindTo(proxy).invokeWithArguments(args);
                }
            }
            try {
                Method defaultMethod;
                if (defaultRepositoryMethods.containsKey(method)) {
                    defaultMethod = (Method)defaultRepositoryMethods.get(method);
                } else {
                    defaultMethod = defaultRepository.getClass().getMethod(method.getName(), method.getParameterTypes());
                    defaultRepositoryMethods.put(method, defaultMethod);
                }
                if (defaultMethod != null) {
                    try {
                        return defaultMethod.invoke(defaultRepository, args);
                    } catch (InvocationTargetException exception) {
                        throw exception.getCause();
                    }
                }
            } catch (NoSuchMethodException | SecurityException ignored) {
                defaultRepositoryMethods.put(method, null);
            }
            RepositoryMethodCaller caller = this.methods.get(method);
            if (caller == null) {
                throw new IllegalArgumentException("cannot proxy " + method);
            }
            return caller.call(persistence, collection, args);
        }));
    }

    private RepositoryDeclaration(Class<T> type, Map<Method, RepositoryMethodCaller> methods, Class<?> pathType, Class<? extends Document> entityType) {
        this.type = type;
        this.methods = methods;
        this.pathType = pathType;
        this.entityType = entityType;
    }
}

