/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.bukkit.Bukkit
 *  org.bukkit.Server
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.utilities.ClassUtil;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.ParseUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;
import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.Server;

public final class VersionUtil {
    public static boolean isSupported(int version) {
        return VersionUtil.getVersion().orElse(-1) >= version;
    }

    public static boolean isSpigot() {
        return ClassUtil.hasClass("org.spigotmc.SpigotConfig");
    }

    public static boolean isPaper() {
        return ClassUtil.hasClass("com.destroystokyo.paper.PaperConfig") || ClassUtil.hasClass("io.papermc.paper.configuration.Configuration");
    }

    public static Optional<String> getStringVersion() {
        String[] nmsVersionSplit = Bukkit.getServer().getClass().getPackage().getName().split("\\.");
        if (nmsVersionSplit.length >= 4) {
            String nmsVersion = nmsVersionSplit[3];
            if (nmsVersion.startsWith("v")) {
                return Optional.of(nmsVersion);
            }
            return Optional.empty();
        }
        return Optional.empty();
    }

    public static Optional<Integer> getVersion() {
        Optional<String> optionalVersion = VersionUtil.getStringVersion();
        if (!optionalVersion.isPresent()) {
            try {
                Method getMinecraftVersion = Server.class.getMethod("getMinecraftVersion", new Class[0]);
                String minecraftVersion = (String)getMinecraftVersion.invoke(Bukkit.getServer(), new Object[0]);
                String[] minecraftVersionSplit = minecraftVersion.split("\\.");
                if (minecraftVersionSplit.length <= 1) {
                    return Optional.empty();
                }
                String minorVersion = minecraftVersion.split("\\.")[1];
                return ParseUtil.parseInteger(minorVersion);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                return Optional.empty();
            }
        }
        String version = optionalVersion.get();
        try {
            return ParseUtil.parseInteger(version.substring(1).split("_")[1]);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Generated
    private VersionUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

