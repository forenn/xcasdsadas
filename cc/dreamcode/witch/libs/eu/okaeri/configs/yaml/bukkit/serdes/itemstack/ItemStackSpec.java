/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack;

import cc.dreamcode.witch.libs.eu.okaeri.configs.yaml.bukkit.serdes.itemstack.ItemStackFormat;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.FIELD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface ItemStackSpec {
    public ItemStackFormat format() default ItemStackFormat.NATURAL;
}

