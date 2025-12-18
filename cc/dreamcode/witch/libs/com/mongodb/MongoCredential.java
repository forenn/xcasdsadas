/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.AuthenticationMechanism;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Evolving;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OidcAuthenticator;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Immutable
public final class MongoCredential {
    private final AuthenticationMechanism mechanism;
    private final String userName;
    private final String source;
    private final char[] password;
    private final Map<String, Object> mechanismProperties;
    public static final String GSSAPI_MECHANISM = AuthenticationMechanism.GSSAPI.getMechanismName();
    public static final String PLAIN_MECHANISM = AuthenticationMechanism.PLAIN.getMechanismName();
    public static final String MONGODB_X509_MECHANISM = AuthenticationMechanism.MONGODB_X509.getMechanismName();
    public static final String SCRAM_SHA_1_MECHANISM = AuthenticationMechanism.SCRAM_SHA_1.getMechanismName();
    public static final String SCRAM_SHA_256_MECHANISM = AuthenticationMechanism.SCRAM_SHA_256.getMechanismName();
    public static final String SERVICE_NAME_KEY = "SERVICE_NAME";
    public static final String CANONICALIZE_HOST_NAME_KEY = "CANONICALIZE_HOST_NAME";
    public static final String JAVA_SASL_CLIENT_PROPERTIES_KEY = "JAVA_SASL_CLIENT_PROPERTIES";
    public static final String JAVA_SUBJECT_PROVIDER_KEY = "JAVA_SUBJECT_PROVIDER";
    public static final String JAVA_SUBJECT_KEY = "JAVA_SUBJECT";
    public static final String AWS_SESSION_TOKEN_KEY = "AWS_SESSION_TOKEN";
    @Beta(value={Beta.Reason.CLIENT})
    public static final String AWS_CREDENTIAL_PROVIDER_KEY = "AWS_CREDENTIAL_PROVIDER";
    public static final String ENVIRONMENT_KEY = "ENVIRONMENT";
    public static final String OIDC_CALLBACK_KEY = "OIDC_CALLBACK";
    public static final String OIDC_HUMAN_CALLBACK_KEY = "OIDC_HUMAN_CALLBACK";
    public static final String ALLOWED_HOSTS_KEY = "ALLOWED_HOSTS";
    public static final List<String> DEFAULT_ALLOWED_HOSTS = Collections.unmodifiableList(Arrays.asList("*.mongodb.net", "*.mongodb-qa.net", "*.mongodb-dev.net", "*.mongodbgov.net", "localhost", "127.0.0.1", "::1"));
    public static final String TOKEN_RESOURCE_KEY = "TOKEN_RESOURCE";

    public static MongoCredential createCredential(String userName, String database, char[] password) {
        return new MongoCredential(null, userName, database, password);
    }

    public static MongoCredential createScramSha1Credential(String userName, String source, char[] password) {
        return new MongoCredential(AuthenticationMechanism.SCRAM_SHA_1, userName, source, password);
    }

    public static MongoCredential createScramSha256Credential(String userName, String source, char[] password) {
        return new MongoCredential(AuthenticationMechanism.SCRAM_SHA_256, userName, source, password);
    }

    public static MongoCredential createMongoX509Credential(String userName) {
        return new MongoCredential(AuthenticationMechanism.MONGODB_X509, userName, "$external", null);
    }

    public static MongoCredential createMongoX509Credential() {
        return new MongoCredential(AuthenticationMechanism.MONGODB_X509, null, "$external", null);
    }

    public static MongoCredential createPlainCredential(String userName, String source, char[] password) {
        return new MongoCredential(AuthenticationMechanism.PLAIN, userName, source, password);
    }

    public static MongoCredential createGSSAPICredential(String userName) {
        return new MongoCredential(AuthenticationMechanism.GSSAPI, userName, "$external", null);
    }

    public static MongoCredential createAwsCredential(@Nullable String userName, @Nullable char[] password) {
        return new MongoCredential(AuthenticationMechanism.MONGODB_AWS, userName, "$external", password);
    }

    public static MongoCredential createOidcCredential(@Nullable String userName) {
        return new MongoCredential(AuthenticationMechanism.MONGODB_OIDC, userName, "$external", null);
    }

    public <T> MongoCredential withMechanismProperty(String key, T value) {
        return new MongoCredential(this, key, value);
    }

    public MongoCredential withMechanism(AuthenticationMechanism mechanism) {
        if (this.mechanism != null) {
            throw new IllegalArgumentException("Mechanism already set");
        }
        return new MongoCredential(mechanism, this.userName, this.source, this.password, this.mechanismProperties);
    }

    MongoCredential(@Nullable AuthenticationMechanism mechanism, @Nullable String userName, String source, @Nullable char[] password) {
        this(mechanism, userName, source, password, Collections.emptyMap());
    }

    MongoCredential(@Nullable AuthenticationMechanism mechanism, @Nullable String userName, String source, @Nullable char[] password, Map<String, Object> mechanismProperties) {
        if (mechanism == AuthenticationMechanism.MONGODB_OIDC) {
            OidcAuthenticator.OidcValidator.validateOidcCredentialConstruction(source, mechanismProperties);
            OidcAuthenticator.OidcValidator.validateCreateOidcCredential(password);
        }
        if (userName == null && !Arrays.asList(AuthenticationMechanism.MONGODB_X509, AuthenticationMechanism.MONGODB_AWS, AuthenticationMechanism.MONGODB_OIDC).contains((Object)mechanism)) {
            throw new IllegalArgumentException("username can not be null");
        }
        if (mechanism == null && password == null) {
            throw new IllegalArgumentException("Password can not be null when the authentication mechanism is unspecified");
        }
        if (this.mechanismRequiresPassword(mechanism) && password == null) {
            throw new IllegalArgumentException("Password can not be null for " + (Object)((Object)mechanism) + " mechanism");
        }
        if ((mechanism == AuthenticationMechanism.GSSAPI || mechanism == AuthenticationMechanism.MONGODB_X509) && password != null) {
            throw new IllegalArgumentException("Password must be null for the " + (Object)((Object)mechanism) + " mechanism");
        }
        if (mechanism == AuthenticationMechanism.MONGODB_AWS && userName != null && password == null) {
            throw new IllegalArgumentException("Password can not be null when username is provided for " + (Object)((Object)mechanism) + " mechanism");
        }
        this.mechanism = mechanism;
        this.userName = userName;
        this.source = Assertions.notNull("source", source);
        this.password = password != null ? (char[])password.clone() : null;
        this.mechanismProperties = new HashMap<String, Object>(mechanismProperties);
    }

    private boolean mechanismRequiresPassword(@Nullable AuthenticationMechanism mechanism) {
        return mechanism == AuthenticationMechanism.PLAIN || mechanism == AuthenticationMechanism.SCRAM_SHA_1 || mechanism == AuthenticationMechanism.SCRAM_SHA_256;
    }

    <T> MongoCredential(MongoCredential from, String mechanismPropertyKey, T mechanismPropertyValue) {
        this(from.mechanism, from.userName, from.source, from.password, MongoCredential.mapWith(from.mechanismProperties, Assertions.notNull("mechanismPropertyKey", mechanismPropertyKey).toLowerCase(), mechanismPropertyValue));
    }

    private static <T> Map<String, Object> mapWith(Map<String, Object> map, String key, T value) {
        HashMap<String, Object> result = new HashMap<String, Object>(map);
        result.put(key, value);
        return result;
    }

    @Nullable
    public String getMechanism() {
        return this.mechanism == null ? null : this.mechanism.getMechanismName();
    }

    @Nullable
    public AuthenticationMechanism getAuthenticationMechanism() {
        return this.mechanism;
    }

    @Nullable
    public String getUserName() {
        return this.userName;
    }

    public String getSource() {
        return this.source;
    }

    @Nullable
    public char[] getPassword() {
        if (this.password == null) {
            return null;
        }
        return (char[])this.password.clone();
    }

    @Nullable
    public <T> T getMechanismProperty(String key, @Nullable T defaultValue) {
        Assertions.notNull("key", key);
        Object value = this.mechanismProperties.get(key.toLowerCase());
        return (T)(value == null ? defaultValue : value);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        MongoCredential that = (MongoCredential)o;
        if (this.mechanism != that.mechanism) {
            return false;
        }
        if (!Arrays.equals(this.password, that.password)) {
            return false;
        }
        if (!this.source.equals(that.source)) {
            return false;
        }
        if (!Objects.equals(this.userName, that.userName)) {
            return false;
        }
        return this.mechanismProperties.equals(that.mechanismProperties);
    }

    public int hashCode() {
        int result = this.mechanism != null ? this.mechanism.hashCode() : 0;
        result = 31 * result + (this.userName != null ? this.userName.hashCode() : 0);
        result = 31 * result + this.source.hashCode();
        result = 31 * result + (this.password != null ? Arrays.hashCode(this.password) : 0);
        result = 31 * result + this.mechanismProperties.hashCode();
        return result;
    }

    public String toString() {
        return "MongoCredential{mechanism=" + (Object)((Object)this.mechanism) + ", userName='" + this.userName + '\'' + ", source='" + this.source + '\'' + ", password=<hidden>, mechanismProperties=<hidden>" + '}';
    }

    public static final class OidcCallbackResult {
        private final String accessToken;
        private final Duration expiresIn;
        @Nullable
        private final String refreshToken;

        public OidcCallbackResult(String accessToken) {
            this(accessToken, Duration.ZERO, null);
        }

        public OidcCallbackResult(String accessToken, Duration expiresIn) {
            this(accessToken, expiresIn, null);
        }

        public OidcCallbackResult(String accessToken, Duration expiresIn, @Nullable String refreshToken) {
            Assertions.notNull("accessToken", accessToken);
            Assertions.notNull("expiresIn", expiresIn);
            if (expiresIn.isNegative()) {
                throw new IllegalArgumentException("expiresIn must not be a negative value");
            }
            this.accessToken = accessToken;
            this.expiresIn = expiresIn;
            this.refreshToken = refreshToken;
        }

        public String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public String getRefreshToken() {
            return this.refreshToken;
        }
    }

    @Evolving
    public static interface IdpInfo {
        public String getIssuer();

        @Nullable
        public String getClientId();

        public List<String> getRequestScopes();
    }

    public static interface OidcCallback {
        public OidcCallbackResult onRequest(OidcCallbackContext var1);
    }

    @Evolving
    public static interface OidcCallbackContext {
        @Nullable
        public String getUserName();

        public Duration getTimeout();

        public int getVersion();

        @Nullable
        public IdpInfo getIdpInfo();

        @Nullable
        public String getRefreshToken();
    }
}

