/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.authentication;

import java.time.Duration;

public final class CredentialInfo {
    private final String accessToken;
    private final Duration expiresIn;

    public CredentialInfo(String accessToken, Duration expiresIn) {
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Duration getExpiresIn() {
        return this.expiresIn;
    }
}

