/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  software.amazon.awssdk.auth.credentials.AwsCredentials
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.AwsSessionCredentials
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.authentication;

import cc.dreamcode.witch.libs.com.mongodb.AwsCredential;
import java.util.function.Supplier;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;

final class AwsSdkV2CredentialSupplier
implements Supplier<AwsCredential> {
    private final AwsCredentialsProvider provider = DefaultCredentialsProvider.create();

    AwsSdkV2CredentialSupplier() {
    }

    @Override
    public AwsCredential get() {
        AwsCredentials credentials = this.provider.resolveCredentials();
        if (credentials instanceof AwsSessionCredentials) {
            AwsSessionCredentials sessionCredentials = (AwsSessionCredentials)credentials;
            return new AwsCredential(sessionCredentials.accessKeyId(), sessionCredentials.secretAccessKey(), sessionCredentials.sessionToken());
        }
        return new AwsCredential(credentials.accessKeyId(), credentials.secretAccessKey(), null);
    }
}

