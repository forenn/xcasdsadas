/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.changestream;

import cc.dreamcode.witch.libs.com.mongodb.MongoNamespace;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.ChangeStreamDocumentCodec;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.OperationType;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.SplitEvent;
import cc.dreamcode.witch.libs.com.mongodb.client.model.changestream.UpdateDescription;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.BsonDateTime;
import cc.dreamcode.witch.libs.org.bson.BsonDocument;
import cc.dreamcode.witch.libs.org.bson.BsonInt64;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonCreator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonExtraElements;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonId;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonIgnore;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.annotations.BsonProperty;
import java.util.Objects;

public final class ChangeStreamDocument<TDocument> {
    @BsonId
    private final BsonDocument resumeToken;
    private final BsonDocument namespaceDocument;
    private final BsonDocument destinationNamespaceDocument;
    private final TDocument fullDocument;
    private final TDocument fullDocumentBeforeChange;
    private final BsonDocument documentKey;
    private final BsonTimestamp clusterTime;
    @BsonProperty(value="operationType")
    private final String operationTypeString;
    @BsonIgnore
    private final OperationType operationType;
    private final UpdateDescription updateDescription;
    private final BsonInt64 txnNumber;
    private final BsonDocument lsid;
    private final BsonDateTime wallTime;
    private final SplitEvent splitEvent;
    @BsonExtraElements
    private final BsonDocument extraElements;

    @BsonCreator
    public ChangeStreamDocument(@Nullable @BsonProperty(value="operationType") String operationTypeString, @BsonProperty(value="resumeToken") BsonDocument resumeToken, @Nullable @BsonProperty(value="ns") BsonDocument namespaceDocument, @Nullable @BsonProperty(value="to") BsonDocument destinationNamespaceDocument, @Nullable @BsonProperty(value="fullDocument") TDocument fullDocument, @Nullable @BsonProperty(value="fullDocumentBeforeChange") TDocument fullDocumentBeforeChange, @Nullable @BsonProperty(value="documentKey") BsonDocument documentKey, @Nullable @BsonProperty(value="clusterTime") BsonTimestamp clusterTime, @Nullable @BsonProperty(value="updateDescription") UpdateDescription updateDescription, @Nullable @BsonProperty(value="txnNumber") BsonInt64 txnNumber, @Nullable @BsonProperty(value="lsid") BsonDocument lsid, @Nullable @BsonProperty(value="wallTime") BsonDateTime wallTime, @Nullable @BsonProperty(value="splitEvent") SplitEvent splitEvent, @Nullable @BsonProperty BsonDocument extraElements) {
        this.resumeToken = resumeToken;
        this.namespaceDocument = namespaceDocument;
        this.destinationNamespaceDocument = destinationNamespaceDocument;
        this.fullDocumentBeforeChange = fullDocumentBeforeChange;
        this.documentKey = documentKey;
        this.fullDocument = fullDocument;
        this.clusterTime = clusterTime;
        this.operationTypeString = operationTypeString;
        this.operationType = operationTypeString == null ? null : OperationType.fromString(operationTypeString);
        this.updateDescription = updateDescription;
        this.txnNumber = txnNumber;
        this.lsid = lsid;
        this.wallTime = wallTime;
        this.splitEvent = splitEvent;
        this.extraElements = extraElements;
    }

    public BsonDocument getResumeToken() {
        return this.resumeToken;
    }

    @BsonIgnore
    @Nullable
    public MongoNamespace getNamespace() {
        if (this.namespaceDocument == null) {
            return null;
        }
        if (!this.namespaceDocument.containsKey("db") || !this.namespaceDocument.containsKey("coll")) {
            return null;
        }
        return new MongoNamespace(this.namespaceDocument.getString("db").getValue(), this.namespaceDocument.getString("coll").getValue());
    }

    @BsonProperty(value="ns")
    @Nullable
    public BsonDocument getNamespaceDocument() {
        return this.namespaceDocument;
    }

    @BsonIgnore
    @Nullable
    public MongoNamespace getDestinationNamespace() {
        if (this.destinationNamespaceDocument == null) {
            return null;
        }
        return new MongoNamespace(this.destinationNamespaceDocument.getString("db").getValue(), this.destinationNamespaceDocument.getString("coll").getValue());
    }

    @BsonProperty(value="to")
    @Nullable
    public BsonDocument getDestinationNamespaceDocument() {
        return this.destinationNamespaceDocument;
    }

    @BsonIgnore
    @Nullable
    public String getDatabaseName() {
        if (this.namespaceDocument == null) {
            return null;
        }
        if (!this.namespaceDocument.containsKey("db")) {
            return null;
        }
        return this.namespaceDocument.getString("db").getValue();
    }

    @Nullable
    public TDocument getFullDocument() {
        return this.fullDocument;
    }

    @Nullable
    public TDocument getFullDocumentBeforeChange() {
        return this.fullDocumentBeforeChange;
    }

    @Nullable
    public BsonDocument getDocumentKey() {
        return this.documentKey;
    }

    @Nullable
    public BsonTimestamp getClusterTime() {
        return this.clusterTime;
    }

    @Nullable
    public String getOperationTypeString() {
        return this.operationTypeString;
    }

    @Nullable
    public OperationType getOperationType() {
        return this.operationType;
    }

    @Nullable
    public UpdateDescription getUpdateDescription() {
        return this.updateDescription;
    }

    @Nullable
    public BsonInt64 getTxnNumber() {
        return this.txnNumber;
    }

    @Nullable
    public BsonDocument getLsid() {
        return this.lsid;
    }

    @Nullable
    public BsonDateTime getWallTime() {
        return this.wallTime;
    }

    @Nullable
    public SplitEvent getSplitEvent() {
        return this.splitEvent;
    }

    @Nullable
    public BsonDocument getExtraElements() {
        return this.extraElements;
    }

    public static <TFullDocument> Codec<ChangeStreamDocument<TFullDocument>> createCodec(Class<TFullDocument> fullDocumentClass, CodecRegistry codecRegistry) {
        return new ChangeStreamDocumentCodec<TFullDocument>(fullDocumentClass, codecRegistry);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ChangeStreamDocument that = (ChangeStreamDocument)o;
        return Objects.equals(this.resumeToken, that.resumeToken) && Objects.equals(this.namespaceDocument, that.namespaceDocument) && Objects.equals(this.destinationNamespaceDocument, that.destinationNamespaceDocument) && Objects.equals(this.fullDocument, that.fullDocument) && Objects.equals(this.fullDocumentBeforeChange, that.fullDocumentBeforeChange) && Objects.equals(this.documentKey, that.documentKey) && Objects.equals(this.clusterTime, that.clusterTime) && Objects.equals(this.operationTypeString, that.operationTypeString) && Objects.equals(this.updateDescription, that.updateDescription) && Objects.equals(this.txnNumber, that.txnNumber) && Objects.equals(this.lsid, that.lsid) && Objects.equals(this.wallTime, that.wallTime) && Objects.equals(this.splitEvent, that.splitEvent) && Objects.equals(this.extraElements, that.extraElements);
    }

    public int hashCode() {
        return Objects.hash(this.resumeToken, this.namespaceDocument, this.destinationNamespaceDocument, this.fullDocument, this.fullDocumentBeforeChange, this.documentKey, this.clusterTime, this.operationTypeString, this.updateDescription, this.txnNumber, this.lsid, this.wallTime, this.splitEvent, this.extraElements);
    }

    public String toString() {
        return "ChangeStreamDocument{ operationType=" + this.operationTypeString + ", resumeToken=" + this.resumeToken + ", namespace=" + this.getNamespace() + ", destinationNamespace=" + this.getDestinationNamespace() + ", fullDocument=" + this.fullDocument + ", fullDocumentBeforeChange=" + this.fullDocumentBeforeChange + ", documentKey=" + this.documentKey + ", clusterTime=" + this.clusterTime + ", updateDescription=" + this.updateDescription + ", txnNumber=" + this.txnNumber + ", lsid=" + this.lsid + ", splitEvent=" + this.splitEvent + ", wallTime=" + this.wallTime + "}";
    }
}

