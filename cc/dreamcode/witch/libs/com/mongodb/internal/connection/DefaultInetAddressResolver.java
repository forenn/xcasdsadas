/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

public class DefaultInetAddressResolver
implements InetAddressResolver {
    @Override
    public List<InetAddress> lookupByName(String host) throws UnknownHostException {
        return Arrays.asList(InetAddress.getAllByName(host));
    }
}

