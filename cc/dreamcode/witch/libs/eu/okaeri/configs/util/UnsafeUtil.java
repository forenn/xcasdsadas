/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.util;

import cc.dreamcode.witch.libs.eu.okaeri.configs.exception.OkaeriException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.NonNull;

@Deprecated
public final class UnsafeUtil {
    public static <T> T allocateInstance(@NonNull Class<T> clazz) throws OkaeriException {
        Object instance;
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        try {
            instance = clazz.newInstance();
        } catch (IllegalAccessException | InstantiationException exception) {
            try {
                instance = UnsafeUtil.allocateInstanceUnsafe(clazz);
            } catch (Exception exception1) {
                throw new OkaeriException("failed to create " + clazz + " instance, neither default constructor available, nor unsafe succeeded");
            }
        }
        return instance;
    }

    private static Object allocateInstanceUnsafe(@NonNull Class<?> clazz) throws Exception {
        if (clazz == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        Class<?> unsafeClazz = Class.forName("sun.misc.Unsafe");
        Field theUnsafeField = unsafeClazz.getDeclaredField("theUnsafe");
        theUnsafeField.setAccessible(true);
        Object unsafeInstance = theUnsafeField.get(null);
        Method allocateInstance = unsafeClazz.getDeclaredMethod("allocateInstance", Class.class);
        return allocateInstance.invoke(unsafeInstance, clazz);
    }
}

