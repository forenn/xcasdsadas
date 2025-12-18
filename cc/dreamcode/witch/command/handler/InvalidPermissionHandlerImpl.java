/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.command.handler;

import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidPermissionHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import lombok.Generated;
import lombok.NonNull;

public class InvalidPermissionHandlerImpl
implements InvalidPermissionHandler {
    private final MessageConfig messageConfig;

    @Override
    public void handle(@NonNull DreamSender<?> dreamSender, @NonNull String permission) {
        if (dreamSender == null) {
            throw new NullPointerException("dreamSender is marked non-null but is null");
        }
        if (permission == null) {
            throw new NullPointerException("permission is marked non-null but is null");
        }
        BukkitSender bukkitSender = (BukkitSender)dreamSender;
        this.messageConfig.noPermission.send(bukkitSender.getHandler(), new MapBuilder<String, String>().put("permission", permission).build());
    }

    @Inject
    @Generated
    public InvalidPermissionHandlerImpl(MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }
}

