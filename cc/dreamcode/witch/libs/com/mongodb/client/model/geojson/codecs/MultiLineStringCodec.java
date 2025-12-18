/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs;

import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.MultiLineString;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs.AbstractGeometryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

public class MultiLineStringCodec
extends AbstractGeometryCodec<MultiLineString> {
    public MultiLineStringCodec(CodecRegistry registry) {
        super(registry, MultiLineString.class);
    }
}

