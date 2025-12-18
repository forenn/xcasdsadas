/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamLogger;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamVersion;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentService;
import java.io.File;
import java.util.Optional;
import lombok.NonNull;

public interface DreamPlatform {
    public void enable(@NonNull ComponentService var1);

    public void disable();

    public File getDataFolder();

    @NonNull
    public DreamLogger getDreamLogger();

    @NonNull
    public DreamVersion getDreamVersion();

    @NonNull
    public ComponentService getComponentService();

    public <T> T registerInjectable(@NonNull String var1, @NonNull T var2);

    public <T> T registerInjectable(@NonNull String var1, Class<T> var2);

    public <T> T registerInjectable(@NonNull T var1);

    public <T> T registerInjectable(Class<T> var1);

    default public void registerExtension(@NonNull ComponentExtension extension) {
        if (extension == null) {
            throw new NullPointerException("extension is marked non-null but is null");
        }
        this.getComponentService().registerExtension(extension);
    }

    default public void registerExtension(@NonNull Class<? extends ComponentExtension> extensionClass) {
        if (extensionClass == null) {
            throw new NullPointerException("extensionClass is marked non-null but is null");
        }
        this.getComponentService().registerExtension(extensionClass);
    }

    public <T> T createInstance(@NonNull Class<T> var1);

    public <T> Optional<T> getInject(@NonNull String var1, @NonNull Class<T> var2);

    public <T> Optional<T> getInject(@NonNull Class<T> var1);
}

