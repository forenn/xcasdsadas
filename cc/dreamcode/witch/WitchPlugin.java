/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.plugin.Plugin
 */
package cc.dreamcode.witch;

import cc.dreamcode.witch.WitchController;
import cc.dreamcode.witch.WitchService;
import cc.dreamcode.witch.command.AdminWitchCommand;
import cc.dreamcode.witch.command.WitchCommand;
import cc.dreamcode.witch.command.handler.InvalidInputHandlerImpl;
import cc.dreamcode.witch.command.handler.InvalidPermissionHandlerImpl;
import cc.dreamcode.witch.command.handler.InvalidSenderHandlerImpl;
import cc.dreamcode.witch.command.handler.InvalidUsageHandlerImpl;
import cc.dreamcode.witch.command.result.BukkitNoticeResolver;
import cc.dreamcode.witch.command.suggestion.ItemSuggestion;
import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.config.PluginConfig;
import cc.dreamcode.witch.hook.FunnyGuilds;
import cc.dreamcode.witch.hook.VaultHook;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitCommandProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.serializer.MenuBuilderSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNoticeProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.serializer.BukkitNoticeSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.DreamVersion;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.DreamBukkitPlatform;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.ConfigurationResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.PluginHookManager;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer.ItemMetaSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.serializer.ItemStackSerializer;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentService;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.other.component.DreamCommandExtension;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.DreamPersistence;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.component.DocumentPersistenceResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.component.DocumentRepositoryResolver;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.nbt.ItemNbtUtil;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.OkaeriSerdesPack;
import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.SerdesBukkit;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.document.DocumentPersistence;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.bukkit.BukkitTasker;
import cc.dreamcode.witch.potion.PotionItemSerializer;
import cc.dreamcode.witch.potion.active.ActivePotionSerializer;
import cc.dreamcode.witch.profile.ProfileCache;
import cc.dreamcode.witch.profile.ProfileController;
import cc.dreamcode.witch.profile.ProfileRepository;
import cc.dreamcode.witch.profile.ProfileScheduler;
import cc.dreamcode.witch.upgrade.UpgradeItemLevelSerializer;
import cc.dreamcode.witch.upgrade.UpgradeItemSerializer;
import cc.dreamcode.witch.upgrade.current.CurrentUpgradeSerializer;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public final class WitchPlugin
extends DreamBukkitPlatform
implements DreamBukkitConfig,
DreamPersistence {
    private static WitchPlugin instance;

    @Override
    public void load(@NonNull ComponentService componentService) {
        if (componentService == null) {
            throw new NullPointerException("componentService is marked non-null but is null");
        }
        instance = this;
        ItemNbtUtil.setPlugin((Plugin)this);
    }

    @Override
    public void enable(@NonNull ComponentService componentService) {
        if (componentService == null) {
            throw new NullPointerException("componentService is marked non-null but is null");
        }
        componentService.setDebug(false);
        this.registerInjectable(BukkitTasker.newPool((Plugin)this));
        this.registerInjectable(BukkitMenuProvider.create((Plugin)this));
        this.registerInjectable(BukkitNoticeProvider.create((Plugin)this));
        this.registerInjectable(BukkitCommandProvider.create((Plugin)this));
        componentService.registerExtension(DreamCommandExtension.class);
        componentService.registerResolver(ConfigurationResolver.class);
        componentService.registerComponent(MessageConfig.class);
        componentService.registerComponent(BukkitNoticeResolver.class);
        componentService.registerComponent(InvalidInputHandlerImpl.class);
        componentService.registerComponent(InvalidPermissionHandlerImpl.class);
        componentService.registerComponent(InvalidSenderHandlerImpl.class);
        componentService.registerComponent(InvalidUsageHandlerImpl.class);
        componentService.registerComponent(PluginConfig.class, pluginConfig -> {
            this.registerInjectable(pluginConfig.storageConfig);
            componentService.registerResolver(DocumentPersistenceResolver.class);
            componentService.registerComponent(DocumentPersistence.class);
            componentService.registerResolver(DocumentRepositoryResolver.class);
            componentService.setDebug(pluginConfig.debug);
        });
        componentService.registerComponent(ItemSuggestion.class);
        componentService.registerComponent(WitchService.class);
        componentService.registerComponent(ProfileRepository.class);
        componentService.registerComponent(ProfileCache.class);
        componentService.registerComponent(ProfileController.class);
        componentService.registerComponent(ProfileScheduler.class);
        componentService.registerComponent(PluginHookManager.class, pluginHookManager -> {
            pluginHookManager.registerHook(VaultHook.class);
            pluginHookManager.registerHook(FunnyGuilds.class);
        });
        componentService.registerComponent(WitchController.class);
        componentService.registerComponent(WitchCommand.class);
        componentService.registerComponent(AdminWitchCommand.class);
    }

    @Override
    public void disable() {
    }

    @Override
    @NonNull
    public DreamVersion getDreamVersion() {
        return DreamVersion.create("Dream-Witch", "1.0.5", "Sebt");
    }

    @Override
    @NonNull
    public OkaeriSerdesPack getConfigSerdesPack() {
        return registry -> {
            registry.register(new BukkitNoticeSerializer());
            registry.register(new MenuBuilderSerializer());
            registry.register(new PotionItemSerializer());
            registry.register(new UpgradeItemSerializer());
            registry.register(new UpgradeItemLevelSerializer());
        };
    }

    @Override
    @NonNull
    public OkaeriSerdesPack getPersistenceSerdesPack() {
        return registry -> {
            registry.register(new SerdesBukkit());
            registry.register(new ActivePotionSerializer());
            registry.register(new CurrentUpgradeSerializer());
            registry.registerExclusive(ItemStack.class, new ItemStackSerializer());
            registry.registerExclusive(ItemMeta.class, new ItemMetaSerializer());
        };
    }

    @Generated
    public static WitchPlugin getInstance() {
        return instance;
    }
}

