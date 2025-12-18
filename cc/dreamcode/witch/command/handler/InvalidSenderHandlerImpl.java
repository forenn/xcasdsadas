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
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidSenderHandler;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;

public class InvalidSenderHandlerImpl
implements InvalidSenderHandler {
    private final MessageConfig messageConfig;

    @Override
    public void handle(@NonNull DreamSender<?> dreamSender, @NonNull List<DreamSender.Type> requireType) {
        if (dreamSender == null) {
            throw new NullPointerException("dreamSender is marked non-null but is null");
        }
        if (requireType == null) {
            throw new NullPointerException("requireType is marked non-null but is null");
        }
        BukkitSender bukkitSender = (BukkitSender)dreamSender;
        if (requireType.contains((Object)DreamSender.Type.CONSOLE)) {
            this.messageConfig.notConsole.send(bukkitSender.getHandler());
            return;
        }
        if (requireType.contains((Object)DreamSender.Type.CLIENT)) {
            this.messageConfig.notPlayer.send(bukkitSender.getHandler());
        }
    }

    @Inject
    @Generated
    public InvalidSenderHandlerImpl(MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }
}

