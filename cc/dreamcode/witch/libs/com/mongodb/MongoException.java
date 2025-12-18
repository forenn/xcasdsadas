/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MongoException
extends RuntimeException {
    public static final String TRANSIENT_TRANSACTION_ERROR_LABEL = "TransientTransactionError";
    public static final String UNKNOWN_TRANSACTION_COMMIT_RESULT_LABEL = "UnknownTransactionCommitResult";
    private static final long serialVersionUID = -4415279469780082174L;
    private final int code;
    private final Set<String> errorLabels = new HashSet<String>();

    @Nullable
    public static MongoException fromThrowable(@Nullable Throwable t) {
        if (t == null) {
            return null;
        }
        return MongoException.fromThrowableNonNull(t);
    }

    public static MongoException fromThrowableNonNull(Throwable t) {
        if (t instanceof MongoException) {
            return (MongoException)t;
        }
        return new MongoException(t.getMessage(), t);
    }

    public MongoException(String msg) {
        super(msg);
        this.code = -3;
    }

    public MongoException(int code, String msg) {
        super(msg);
        this.code = code;
    }

    public MongoException(@Nullable String msg, @Nullable Throwable t) {
        super(msg, t);
        this.code = -4;
    }

    public MongoException(int code, String msg, Throwable t) {
        super(msg, t);
        this.code = code;
        if (t instanceof MongoException) {
            this.addLabels(((MongoException)t).getErrorLabels());
        }
    }

    public MongoException(int code, String msg, BsonDocument response) {
        super(msg);
        this.code = code;
        this.addLabels(response.getArray("errorLabels", new BsonArray()));
    }

    public int getCode() {
        return this.code;
    }

    public void addLabel(String errorLabel) {
        Assertions.notNull("errorLabel", errorLabel);
        this.errorLabels.add(errorLabel);
    }

    public void removeLabel(String errorLabel) {
        Assertions.notNull("errorLabel", errorLabel);
        this.errorLabels.remove(errorLabel);
    }

    public Set<String> getErrorLabels() {
        return Collections.unmodifiableSet(this.errorLabels);
    }

    public boolean hasErrorLabel(String errorLabel) {
        Assertions.notNull("errorLabel", errorLabel);
        return this.errorLabels.contains(errorLabel);
    }

    protected void addLabels(BsonArray labels) {
        for (BsonValue errorLabel : labels) {
            this.addLabel(errorLabel.asString().getValue());
        }
    }

    protected void addLabels(Collection<String> labels) {
        for (String errorLabel : labels) {
            this.addLabel(errorLabel);
        }
    }
}

