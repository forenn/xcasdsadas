/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs;

import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.GeometryCollection;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.codecs.AbstractGeometryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

public class GeometryCollectionCodec
extends AbstractGeometryCodec<GeometryCollection> {
    public GeometryCollectionCodec(CodecRegistry registry) {
        super(registry, GeometryCollection.class);
    }
}

