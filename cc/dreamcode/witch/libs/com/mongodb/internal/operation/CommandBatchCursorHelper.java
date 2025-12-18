/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.operation;

import cc.dreamcode.witch.libs.com.mongodb.MongoCommandException;
import cc.dreamcode.witch.libs.com.mongodb.MongoCursorNotFoundException;
import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.MongoQueryException;
import cc.dreamcode.witch.libs.com.mongodb.ServerCursor;
import cc.dreamcode.witch.libs.com.mongodb.connection.ConnectionDescription;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.CommandCursorResult;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.DocumentHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.OperationHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.operation.ServerVersionHelper;
import cc.dreamcode.witch.libs.com.mongodb.internal.validator.NoOpFieldNameValidator;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonInt32;
import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.BsonString;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.FieldNameValidator;
import java.util.Collections;

final class CommandBatchCursorHelper {
    static final String FIRST_BATCH = "firstBatch";
    static final String NEXT_BATCH = "nextBatch";
    static final FieldNameValidator NO_OP_FIELD_NAME_VALIDATOR = new NoOpFieldNameValidator();
    static final String MESSAGE_IF_CLOSED_AS_CURSOR = "Cursor has been closed";
    static final String MESSAGE_IF_CLOSED_AS_ITERATOR = "Iterator has been closed";
    static final String MESSAGE_IF_CONCURRENT_OPERATION = "Another operation is currently in progress, concurrent operations are not supported";

    static BsonDocument getMoreCommandDocument(long cursorId, ConnectionDescription connectionDescription, MongoNamespace namespace, int batchSize, long maxTimeMS, @Nullable BsonValue comment) {
        BsonDocument document = new BsonDocument("getMore", new BsonInt64(cursorId)).append("collection", new BsonString(namespace.getCollectionName()));
        if (batchSize != 0) {
            document.append("batchSize", new BsonInt32(batchSize));
        }
        if (maxTimeMS != 0L) {
            document.append("maxTimeMS", new BsonInt64(maxTimeMS));
        }
        if (ServerVersionHelper.serverIsAtLeastVersionFourDotFour(connectionDescription)) {
            DocumentHelper.putIfNotNull(document, "comment", comment);
        }
        return document;
    }

    static <T> CommandCursorResult<T> logCommandCursorResult(CommandCursorResult<T> commandCursorResult) {
        if (OperationHelper.LOGGER.isDebugEnabled()) {
            OperationHelper.LOGGER.debug(String.format("Received batch of %d documents with cursorId %d from server %s", commandCursorResult.getResults().size(), commandCursorResult.getCursorId(), commandCursorResult.getServerAddress()));
        }
        return commandCursorResult;
    }

    static BsonDocument getKillCursorsCommand(MongoNamespace namespace, ServerCursor serverCursor) {
        return new BsonDocument("killCursors", new BsonString(namespace.getCollectionName())).append("cursors", new BsonArray(Collections.singletonList(new BsonInt64(serverCursor.getId()))));
    }

    static MongoQueryException translateCommandException(MongoCommandException commandException, ServerCursor cursor) {
        if (commandException.getErrorCode() == 43) {
            return new MongoCursorNotFoundException(cursor.getId(), commandException.getResponse(), cursor.getAddress());
        }
        return new MongoQueryException(commandException.getResponse(), commandException.getServerAddress());
    }

    private CommandBatchCursorHelper() {
    }
}

