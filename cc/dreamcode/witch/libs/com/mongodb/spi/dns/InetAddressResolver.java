/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.spi.dns;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

@ThreadSafe
public interface InetAddressResolver {
    public List<InetAddress> lookupByName(String var1) throws UnknownHostException;
}

