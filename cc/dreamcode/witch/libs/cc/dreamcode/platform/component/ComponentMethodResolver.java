/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamLogger;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injectable;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Map;
import lombok.NonNull;

public interface ComponentMethodResolver<T extends Annotation> {
    public boolean isAssignableFrom(@NonNull Class<T> var1);

    public String getComponentName();

    public Map<String, Object> getMetas(@NonNull T var1);

    public void apply(@NonNull Injector var1, @NonNull T var2, @NonNull Method var3, @NonNull Object var4);

    default public void register(@NonNull Injector injector, @NonNull T t, @NonNull Method method, @NonNull Object instance, boolean debug) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (t == null) {
            throw new NullPointerException("t is marked non-null but is null");
        }
        if (method == null) {
            throw new NullPointerException("method is marked non-null but is null");
        }
        if (instance == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        long start = System.currentTimeMillis();
        this.apply(injector, t, method, instance);
        long took = System.currentTimeMillis() - start;
        if (debug) {
            injector.getInjectable("", DreamLogger.class).map(Injectable::getObject).ifPresent(dreamLogger -> dreamLogger.info(new DreamLogger.Builder().type("Added " + this.getComponentName() + " method component").name(instance.getClass().getSimpleName()).took(took).meta(this.getMetas(t)).build()));
        }
    }
}

