/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.MongoChangeStreamException;
import cc.dreamcode.witch.libs.com.mongodb.MongoClientException;
import cc.dreamcode.witch.libs.com.mongodb.MongoCursorNotFoundException;
import cc.dreamcode.witch.libs.com.mongodb.MongoException;
import cc.dreamcode.witch.libs.com.mongodb.MongoInterruptedException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNotPrimaryException;
import cc.dreamcode.witch.libs.com.mongodb.MongoSocketException;
import java.util.Arrays;
import java.util.List;

final class ChangeStreamBatchCursorHelper {
    static final List<Integer> RETRYABLE_SERVER_ERROR_CODES = Arrays.asList(6, 7, 63, 89, 91, 133, 150, 189, 234, 262, 9001, 10107, 11600, 11602, 13388, 13435, 13436);
    static final String RESUMABLE_CHANGE_STREAM_ERROR_LABEL = "ResumableChangeStreamError";

    static boolean isResumableError(Throwable t, int maxWireVersion) {
        if (!(t instanceof MongoException) || t instanceof MongoChangeStreamException || t instanceof MongoInterruptedException) {
            return false;
        }
        if (t instanceof MongoNotPrimaryException || t instanceof MongoCursorNotFoundException || t instanceof MongoSocketException | t instanceof MongoClientException) {
            return true;
        }
        if (maxWireVersion >= 9) {
            return ((MongoException)t).getErrorLabels().contains(RESUMABLE_CHANGE_STREAM_ERROR_LABEL);
        }
        return RETRYABLE_SERVER_ERROR_CODES.contains(((MongoException)t).getCode());
    }

    private ChangeStreamBatchCursorHelper() {
    }
}

