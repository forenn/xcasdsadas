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
import java.util.Map;
import lombok.NonNull;

public interface ComponentClassResolver<T> {
    public boolean isAssignableFrom(@NonNull Class<T> var1);

    public String getComponentName();

    public Map<String, Object> getMetas(@NonNull T var1);

    public T resolve(@NonNull Injector var1, @NonNull Class<T> var2);

    default public T register(@NonNull Injector injector, @NonNull Class<T> type, boolean debug) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        long start = System.currentTimeMillis();
        T instance = this.resolve(injector, type);
        injector.registerInjectable(instance);
        long took = System.currentTimeMillis() - start;
        if (debug) {
            injector.getInjectable("", DreamLogger.class).map(Injectable::getObject).ifPresent(dreamLogger -> dreamLogger.info(new DreamLogger.Builder().type("Added " + this.getComponentName() + " component").name(type.getSimpleName()).took(took).meta(this.getMetas(instance)).build()));
        }
        return instance;
    }
}

