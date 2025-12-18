/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.component;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.component.ComponentService;
import lombok.NonNull;

public interface ComponentExtension {
    public void register(@NonNull ComponentService var1);
}

