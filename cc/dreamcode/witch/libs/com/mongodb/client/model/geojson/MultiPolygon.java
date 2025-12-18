/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.geojson;

import cc.dreamcode.witch.libs.com.mongodb.assertions.Assertions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.CoordinateReferenceSystem;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.GeoJsonObjectType;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.Geometry;
import cc.dreamcode.witch.libs.com.mongodb.client.model.geojson.PolygonCoordinates;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.Collections;
import java.util.List;

public final class MultiPolygon
extends Geometry {
    private final List<PolygonCoordinates> coordinates;

    public MultiPolygon(List<PolygonCoordinates> coordinates) {
        this(null, coordinates);
    }

    public MultiPolygon(@Nullable CoordinateReferenceSystem coordinateReferenceSystem, List<PolygonCoordinates> coordinates) {
        super(coordinateReferenceSystem);
        Assertions.notNull("coordinates", coordinates);
        Assertions.doesNotContainNull("coordinates", coordinates);
        this.coordinates = Collections.unmodifiableList(coordinates);
    }

    @Override
    public GeoJsonObjectType getType() {
        return GeoJsonObjectType.MULTI_POLYGON;
    }

    public List<PolygonCoordinates> getCoordinates() {
        return this.coordinates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        MultiPolygon that = (MultiPolygon)o;
        return this.coordinates.equals(that.coordinates);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.coordinates.hashCode();
        return result;
    }

    public String toString() {
        return "MultiPolygon{coordinates=" + this.coordinates + (this.getCoordinateReferenceSystem() == null ? "" : ", coordinateReferenceSystem=" + this.getCoordinateReferenceSystem()) + '}';
    }
}

