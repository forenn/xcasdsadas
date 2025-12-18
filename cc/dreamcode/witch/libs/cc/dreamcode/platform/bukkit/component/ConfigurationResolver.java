/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.configuration.Configuration;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer.ItemMetaSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer.ItemStackSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentClassResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.exception.PlatformException;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.configs.ConfigManager;
import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.SerdesCommons;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.YamlBukkitConfigurer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.SerdesBukkit;
import cc.dreamcode.witch.libs.eu.okaeri.injector.Injector;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ConfigurationResolver
implements ComponentClassResolver<OkaeriConfig> {
    private final DreamPlatform dreamPlatform;

    @Inject
    public ConfigurationResolver(DreamPlatform dreamPlatform) {
        this.dreamPlatform = dreamPlatform;
    }

    @Override
    public boolean isAssignableFrom(@NonNull Class<OkaeriConfig> type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        return OkaeriConfig.class.isAssignableFrom(type);
    }

    @Override
    public String getComponentName() {
        return "configuration";
    }

    @Override
    public Map<String, Object> getMetas(@NonNull OkaeriConfig okaeriConfig) {
        if (okaeriConfig == null) {
            throw new NullPointerException("okaeriConfig is marked non-null but is null");
        }
        Configuration configuration = okaeriConfig.getClass().getAnnotation(Configuration.class);
        if (configuration == null) {
            throw new PlatformException("OkaeriConfig must have @Configuration annotation.");
        }
        return new MapBuilder<String, String>().put("path", configuration.child()).put("sub-configs", Arrays.stream(okaeriConfig.getClass().getDeclaredFields()).filter(field -> OkaeriConfig.class.isAssignableFrom(field.getType())).map(Field::getName).collect(Collectors.joining(", "))).build();
    }

    @Override
    public OkaeriConfig resolve(@NonNull Injector injector, @NonNull Class<OkaeriConfig> type) {
        if (injector == null) {
            throw new NullPointerException("injector is marked non-null but is null");
        }
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        Configuration configuration = type.getAnnotation(Configuration.class);
        if (configuration == null) {
            throw new PlatformException("OkaeriConfig must have @Configuration annotation.");
        }
        if (!DreamBukkitConfig.class.isAssignableFrom(this.dreamPlatform.getClass())) {
            throw new PlatformException(this.dreamPlatform.getClass().getSimpleName() + " must have DreamBukkitConfig implementation.");
        }
        DreamBukkitConfig dreamBukkitConfig = (DreamBukkitConfig)((Object)this.dreamPlatform);
        return ConfigManager.create(type, it -> {
            it.withConfigurer(new YamlBukkitConfigurer(), new SerdesBukkit(), new SerdesCommons());
            it.withBindFile(new File(this.dreamPlatform.getDataFolder(), configuration.child()));
            it.withRemoveOrphans(configuration.removeOrphans());
            it.withSerdesPack(registry -> {
                registry.registerExclusive(ItemStack.class, new ItemStackSerializer());
                registry.registerExclusive(ItemMeta.class, new ItemMetaSerializer());
                registry.register(dreamBukkitConfig.getConfigSerdesPack());
            });
            it.saveDefaults();
            it.load(true);
        });
    }
}

