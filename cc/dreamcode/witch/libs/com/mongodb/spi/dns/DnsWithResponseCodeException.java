/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.spi.dns;

import cc.dreamcode.witch.libs.com.mongodb.spi.dns.DnsException;

public class DnsWithResponseCodeException
extends DnsException {
    private static final long serialVersionUID = 1L;
    private final int responseCode;

    public DnsWithResponseCodeException(String message, int responseCode, Throwable cause) {
        super(message, cause);
        this.responseCode = responseCode;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}

