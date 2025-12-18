/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.command;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.libs.cc.dreamcode.command.CommandBase;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Command;
import cc.dreamcode.witch.libs.cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.Tasker;
import cc.dreamcode.witch.menu.WitchMainMenu;
import lombok.Generated;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

@Command(name="witch")
public class WitchCommand
implements CommandBase {
    private final WitchPlugin witchPlugin;
    private final Tasker tasker;

    @Executor(description="Otwiera GUI z wiedzma.")
    void open(Player player) {
        this.tasker.newSharedChain("witch-menu").supplyAsync(() -> {
            WitchMainMenu witchMainMenu = this.witchPlugin.createInstance(WitchMainMenu.class);
            return witchMainMenu.build((HumanEntity)player);
        }).acceptSync(bukkitMenu -> bukkitMenu.open((HumanEntity)player)).execute();
    }

    @Inject
    @Generated
    public WitchCommand(WitchPlugin witchPlugin, Tasker tasker) {
        this.witchPlugin = witchPlugin;
        this.tasker = tasker;
    }
}

