/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.json;

import cc.dreamcode.witch.libs.org.bson.AbstractBsonWriter;
import cc.dreamcode.witch.libs.org.bson.BsonBinary;
import cc.dreamcode.witch.libs.org.bson.BsonContextType;
import cc.dreamcode.witch.libs.org.bson.BsonDbPointer;
import cc.dreamcode.witch.libs.org.bson.BsonRegularExpression;
import cc.dreamcode.witch.libs.org.bson.BsonTimestamp;
import cc.dreamcode.witch.libs.org.bson.json.JsonMode;
import cc.dreamcode.witch.libs.org.bson.json.JsonWriterSettings;
import cc.dreamcode.witch.libs.org.bson.json.StrictCharacterStreamJsonWriter;
import cc.dreamcode.witch.libs.org.bson.json.StrictCharacterStreamJsonWriterSettings;
import cc.dreamcode.witch.libs.org.bson.types.Decimal128;
import cc.dreamcode.witch.libs.org.bson.types.ObjectId;
import java.io.Writer;

public class JsonWriter
extends AbstractBsonWriter {
    private final JsonWriterSettings settings;
    private final StrictCharacterStreamJsonWriter strictJsonWriter;

    public JsonWriter(Writer writer) {
        this(writer, JsonWriterSettings.builder().build());
    }

    public JsonWriter(Writer writer, JsonWriterSettings settings) {
        super(settings);
        this.settings = settings;
        this.setContext(new Context(null, BsonContextType.TOP_LEVEL));
        this.strictJsonWriter = new StrictCharacterStreamJsonWriter(writer, StrictCharacterStreamJsonWriterSettings.builder().indent(settings.isIndent()).newLineCharacters(settings.getNewLineCharacters()).indentCharacters(settings.getIndentCharacters()).maxLength(settings.getMaxLength()).build());
    }

    public Writer getWriter() {
        return this.strictJsonWriter.getWriter();
    }

    @Override
    protected Context getContext() {
        return (Context)super.getContext();
    }

    @Override
    protected void doWriteName(String name) {
        this.strictJsonWriter.writeName(name);
    }

    @Override
    protected void doWriteStartDocument() {
        this.strictJsonWriter.writeStartObject();
        BsonContextType contextType = this.getState() == AbstractBsonWriter.State.SCOPE_DOCUMENT ? BsonContextType.SCOPE_DOCUMENT : BsonContextType.DOCUMENT;
        this.setContext(new Context(this.getContext(), contextType));
    }

    @Override
    protected void doWriteEndDocument() {
        this.strictJsonWriter.writeEndObject();
        if (this.getContext().getContextType() == BsonContextType.SCOPE_DOCUMENT) {
            this.setContext(this.getContext().getParentContext());
            this.writeEndDocument();
        } else {
            this.setContext(this.getContext().getParentContext());
        }
    }

    @Override
    protected void doWriteStartArray() {
        this.strictJsonWriter.writeStartArray();
        this.setContext(new Context(this.getContext(), BsonContextType.ARRAY));
    }

    @Override
    protected void doWriteEndArray() {
        this.strictJsonWriter.writeEndArray();
        this.setContext(this.getContext().getParentContext());
    }

    @Override
    protected void doWriteBinaryData(BsonBinary binary) {
        this.settings.getBinaryConverter().convert(binary, this.strictJsonWriter);
    }

    @Override
    public void doWriteBoolean(boolean value) {
        this.settings.getBooleanConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteDateTime(long value) {
        this.settings.getDateTimeConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteDBPointer(BsonDbPointer value) {
        if (this.settings.getOutputMode() == JsonMode.EXTENDED) {
            this.strictJsonWriter.writeStartObject();
            this.strictJsonWriter.writeStartObject("$dbPointer");
            this.strictJsonWriter.writeString("$ref", value.getNamespace());
            this.strictJsonWriter.writeName("$id");
            this.doWriteObjectId(value.getId());
            this.strictJsonWriter.writeEndObject();
            this.strictJsonWriter.writeEndObject();
        } else {
            this.strictJsonWriter.writeStartObject();
            this.strictJsonWriter.writeString("$ref", value.getNamespace());
            this.strictJsonWriter.writeName("$id");
            this.doWriteObjectId(value.getId());
            this.strictJsonWriter.writeEndObject();
        }
    }

    @Override
    protected void doWriteDouble(double value) {
        this.settings.getDoubleConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteInt32(int value) {
        this.settings.getInt32Converter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteInt64(long value) {
        this.settings.getInt64Converter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteDecimal128(Decimal128 value) {
        this.settings.getDecimal128Converter().convert(value, this.strictJsonWriter);
    }

    @Override
    protected void doWriteJavaScript(String code) {
        this.settings.getJavaScriptConverter().convert(code, this.strictJsonWriter);
    }

    @Override
    protected void doWriteJavaScriptWithScope(String code) {
        this.writeStartDocument();
        this.writeString("$code", code);
        this.writeName("$scope");
    }

    @Override
    protected void doWriteMaxKey() {
        this.settings.getMaxKeyConverter().convert(null, this.strictJsonWriter);
    }

    @Override
    protected void doWriteMinKey() {
        this.settings.getMinKeyConverter().convert(null, this.strictJsonWriter);
    }

    @Override
    public void doWriteNull() {
        this.settings.getNullConverter().convert(null, this.strictJsonWriter);
    }

    @Override
    public void doWriteObjectId(ObjectId objectId) {
        this.settings.getObjectIdConverter().convert(objectId, this.strictJsonWriter);
    }

    @Override
    public void doWriteRegularExpression(BsonRegularExpression regularExpression) {
        this.settings.getRegularExpressionConverter().convert(regularExpression, this.strictJsonWriter);
    }

    @Override
    public void doWriteString(String value) {
        this.settings.getStringConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    public void doWriteSymbol(String value) {
        this.settings.getSymbolConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    public void doWriteTimestamp(BsonTimestamp value) {
        this.settings.getTimestampConverter().convert(value, this.strictJsonWriter);
    }

    @Override
    public void doWriteUndefined() {
        this.settings.getUndefinedConverter().convert(null, this.strictJsonWriter);
    }

    @Override
    public void flush() {
        this.strictJsonWriter.flush();
    }

    public boolean isTruncated() {
        return this.strictJsonWriter.isTruncated();
    }

    @Override
    protected boolean abortPipe() {
        return this.strictJsonWriter.isTruncated();
    }

    public class Context
    extends AbstractBsonWriter.Context {
        public Context(Context parentContext, BsonContextType contextType) {
            super(parentContext, contextType);
        }

        @Override
        public Context getParentContext() {
            return (Context)super.getParentContext();
        }
    }
}

