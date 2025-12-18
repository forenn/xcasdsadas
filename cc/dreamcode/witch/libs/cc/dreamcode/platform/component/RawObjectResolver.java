/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;

public class RawObjectResolver
implements ComponentClassResolver {
    public boolean isAssignableFrom(@NonNull Class type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return true;
    }

    @Override
    public String getComponentName() {
        return "raw-component";
    }

    public Map<String, Object> getMetas(@NonNull Object o) {
        if (o == null) {
            throw new NullPointerException("o is marked non-null but is null");
        }
        return new HashMap<String, Object>();
    }

    public Object resolve(@NonNull Injector injector, @NonNull Class type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return injector.createInstance(type);
    }
}

