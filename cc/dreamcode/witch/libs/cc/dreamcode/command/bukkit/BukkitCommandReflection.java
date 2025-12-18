/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.Server
 *  org.bukkit.command.SimpleCommandMap
 *  org.bukkit.plugin.SimplePluginManager
 */
package cc.dreamcode.witch.libs.cc.dreamcode.command.bukkit;

import java.lang.reflect.Field;
import lombok.Generated;
import org.bukkit.Server;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.SimplePluginManager;

public final class BukkitCommandReflection {
    public static SimpleCommandMap getSimpleCommandMap(Server server) {
        SimplePluginManager spm = (SimplePluginManager)server.getPluginManager();
        Field f = null;
        try {
            f = SimplePluginManager.class.getDeclaredField("commandMap");
        } catch (Exception e) {
            e.printStackTrace();
        }
        assert (f != null);
        f.setAccessible(true);
        try {
            return (SimpleCommandMap)f.get(spm);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Generated
    private BukkitCommandReflection() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

