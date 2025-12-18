/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.command.handler;

import cc.dreamcode.witch.config.MessageConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.command.DreamSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit.BukkitSender;
import cc.dreamcode.witch.libs.cc.dreamcode.command.handler.InvalidInputHandler;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class InvalidInputHandlerImpl
implements InvalidInputHandler {
    private final MessageConfig messageConfig;

    @Override
    public void handle(@NonNull DreamSender<?> dreamSender, @NonNull Class<?> requiringClass, @NonNull String input) {
        if (dreamSender == null) {
            throw new NullPointerException("dreamSender is marked non-null but is null");
        }
        if (requiringClass == null) {
            throw new NullPointerException("requiringClass is marked non-null but is null");
        }
        if (input == null) {
            throw new NullPointerException("input is marked non-null but is null");
        }
        BukkitSender bukkitSender = (BukkitSender)dreamSender;
        if (requiringClass.isAssignableFrom(Player.class)) {
            this.messageConfig.playerNotFound.send(bukkitSender.getHandler());
            return;
        }
        if (requiringClass.isAssignableFrom(World.class)) {
            this.messageConfig.worldNotFound.send(bukkitSender.getHandler());
            return;
        }
        this.messageConfig.invalidFormat.send(bukkitSender.getHandler(), new MapBuilder<String, String>().put("input", input).build());
    }

    @Inject
    @Generated
    public InvalidInputHandlerImpl(MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }
}

