/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs;

import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.LineString;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs.AbstractGeometryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

public class LineStringCodec
extends AbstractGeometryCodec<LineString> {
    public LineStringCodec(CodecRegistry registry) {
        super(registry, LineString.class);
    }
}

