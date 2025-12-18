/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.hook;

import cc.dreamcode.witch.WitchPlugin;
import cc.dreamcode.witch.hook.FunnyGuildsController;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.PluginHook;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.hook.annotation.Hook;
import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import lombok.Generated;

@Hook(name="FunnyGuilds")
public class FunnyGuilds
implements PluginHook {
    private final WitchPlugin witchPlugin;

    @Override
    public void onInit() {
        this.witchPlugin.getComponentService().registerComponent(FunnyGuildsController.class);
    }

    @Inject
    @Generated
    public FunnyGuilds(WitchPlugin witchPlugin) {
        this.witchPlugin = witchPlugin;
    }
}

