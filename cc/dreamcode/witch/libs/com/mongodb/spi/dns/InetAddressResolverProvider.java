/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.spi.dns;

import cc.dreamcode.witch.libs.com.mongodb.spi.dns.InetAddressResolver;

public interface InetAddressResolverProvider {
    public InetAddressResolver create();
}

