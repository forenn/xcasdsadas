/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

@Beta(value={Beta.Reason.CLIENT})
public final class AwsCredential {
    private final String accessKeyId;
    private final String secretAccessKey;
    private final String sessionToken;

    public AwsCredential(String accessKeyId, String secretAccessKey, @Nullable String sessionToken) {
        this.accessKeyId = Assertions.notNull("accessKeyId", accessKeyId);
        this.secretAccessKey = Assertions.notNull("secretAccessKey", secretAccessKey);
        this.sessionToken = sessionToken;
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    @Nullable
    public String getSessionToken() {
        return this.sessionToken;
    }
}

