/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.amazonaws.auth.AWSCredentials
 *  com.amazonaws.auth.AWSCredentialsProvider
 *  com.amazonaws.auth.AWSSessionCredentials
 *  com.amazonaws.auth.DefaultAWSCredentialsProviderChain
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.authentication;

import cc.dreamcode.witch.libs.com.mongodb.AwsCredential;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import java.util.function.Supplier;

final class AwsSdkV1CredentialSupplier
implements Supplier<AwsCredential> {
    private final AWSCredentialsProvider provider = DefaultAWSCredentialsProviderChain.getInstance();

    AwsSdkV1CredentialSupplier() {
    }

    @Override
    public AwsCredential get() {
        AWSCredentials credentials = this.provider.getCredentials();
        if (credentials instanceof AWSSessionCredentials) {
            AWSSessionCredentials sessionCredentials = (AWSSessionCredentials)credentials;
            return new AwsCredential(sessionCredentials.getAWSAccessKeyId(), sessionCredentials.getAWSSecretKey(), sessionCredentials.getSessionToken());
        }
        return new AwsCredential(credentials.getAWSAccessKeyId(), credentials.getAWSSecretKey(), null);
    }
}

