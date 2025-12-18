/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.resolver;

import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.ObjectTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.command.resolver.transformer.array.ArrayTransformer;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.NonNull;

public class ResolverCache {
    private final List<ObjectTransformer<?>> objectTransformers = new ArrayList();
    private final List<ArrayTransformer<?>> arrayTransformers = new ArrayList();
    private final Map<Class<?>, List<Class<?>>> assignableClasses = new HashMap();

    public <T> Optional<ObjectTransformer<T>> get(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.objectTransformers.stream().filter(objectTransformer -> {
            List<Class<?>> classList = this.assignableClasses.get(objectTransformer.getGeneric());
            if (classList == null) {
                return objectTransformer.isAssignableFrom(type);
            }
            return objectTransformer.isAssignableFrom(type) || classList.contains(type);
        }).map(objectTransformer -> objectTransformer).findAny();
    }

    public <T> Optional<ArrayTransformer<T>> getArray(@NonNull Class<T> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return this.arrayTransformers.stream().filter(arrayTransformer -> {
            List<Class<?>> classList = this.assignableClasses.get(arrayTransformer.getGeneric());
            if (classList == null) {
                return arrayTransformer.isAssignableFrom(type);
            }
            return arrayTransformer.isAssignableFrom(type) || classList.contains(type);
        }).map(arrayTransformer -> arrayTransformer).findAny();
    }

    public List<ObjectTransformer<?>> getObjectTransformers() {
        return new ArrayList(this.objectTransformers);
    }

    public ResolverCache add(@NonNull ObjectTransformer<?> objectTransformer) {
        if (objectTransformer == null) {
            throw new NullPointerException("objectTransformer is marked non-null but is null");
        }
        this.objectTransformers.add(objectTransformer);
        return this;
    }

    public ResolverCache add(@NonNull ArrayTransformer<?> arrayTransformer) {
        if (arrayTransformer == null) {
            throw new NullPointerException("arrayTransformer is marked non-null but is null");
        }
        this.arrayTransformers.add(arrayTransformer);
        return this;
    }

    public ResolverCache addAssignableClass(@NonNull Class<?> from, @NonNull Class<?> to) {
        if (from == null) {
            throw new NullPointerException("from is marked non-null but is null");
        }
        if (to == null) {
            throw new NullPointerException("to is marked non-null but is null");
        }
        List<Class<?>> classList = this.assignableClasses.get(from);
        if (classList == null) {
            this.assignableClasses.put(from, ListBuilder.of(to));
            return this;
        }
        classList.add(to);
        return this;
    }

    public ResolverCache remove(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        this.objectTransformers.removeIf(objectTransformer -> objectTransformer.isAssignableFrom(type));
        return this;
    }

    public ResolverCache removeArray(@NonNull Class<?> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        this.arrayTransformers.removeIf(arrayTransformer -> arrayTransformer.isAssignableFrom(type));
        return this;
    }

    public ResolverCache removeAssignableClass(@NonNull Class<?> from, @NonNull Class<?> to) {
        if (from == null) {
            throw new NullPointerException("from is marked non-null but is null");
        }
        if (to == null) {
            throw new NullPointerException("to is marked non-null but is null");
        }
        List<Class<?>> classList = this.assignableClasses.get(from);
        if (classList == null) {
            return this;
        }
        classList.remove(to);
        return this;
    }
}

