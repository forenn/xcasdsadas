/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.geojson;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.CoordinateReferenceSystemType;

@Immutable
public abstract class CoordinateReferenceSystem {
    public abstract CoordinateReferenceSystemType getType();
}

