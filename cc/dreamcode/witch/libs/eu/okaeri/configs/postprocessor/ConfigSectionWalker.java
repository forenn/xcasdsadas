/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.postprocessor;

import cc.dreamcode.witch.libs.eu.okaeri.configs.postprocessor.ConfigLineInfo;
import java.util.List;

public interface ConfigSectionWalker {
    public boolean isKey(String var1);

    public boolean isKeyMultilineStart(String var1);

    public String readName(String var1);

    public String update(String var1, ConfigLineInfo var2, List<ConfigLineInfo> var3);
}

