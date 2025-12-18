/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.spi.dns;

import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.spi.dns.DnsException;
import java.util.List;

@ThreadSafe
public interface DnsClient {
    public List<String> getResourceRecordData(String var1, String var2) throws DnsException;
}

