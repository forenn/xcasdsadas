/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.authentication;

import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.internal.authentication.AzureCredentialHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.authentication.CredentialInfo;
import cc.dreamcode.witch.libs.com.mongodb.internal.authentication.HttpHelper;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import java.time.Duration;
import java.util.HashMap;

public final class GcpCredentialHelper {
    public static BsonDocument obtainFromEnvironment() {
        String endpoint = "http://metadata.google.internal/computeMetadata/v1/instance/service-accounts/default/token";
        HashMap<String, String> header = new HashMap<String, String>();
        header.put("Metadata-Flavor", "Google");
        String response = HttpHelper.getHttpContents("GET", endpoint, header);
        BsonDocument responseDocument = BsonDocument.parse(response);
        if (responseDocument.containsKey("access_token")) {
            return new BsonDocument("accessToken", responseDocument.get("access_token"));
        }
        throw new MongoClientException("access_token is missing from GCE metadata response.  Full response is ''" + response);
    }

    public static CredentialInfo fetchGcpCredentialInfo(String audience) {
        String endpoint = "http://metadata/computeMetadata/v1/instance/service-accounts/default/identity?audience=" + AzureCredentialHelper.getEncoded(audience);
        HashMap<String, String> header = new HashMap<String, String>();
        header.put("Metadata-Flavor", "Google");
        String response = HttpHelper.getHttpContents("GET", endpoint, header);
        return new CredentialInfo(response, Duration.ZERO);
    }

    private GcpCredentialHelper() {
    }
}

