/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.selector;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import java.util.List;

@ThreadSafe
public interface ServerSelector {
    public List<ServerDescription> select(ClusterDescription var1);
}

