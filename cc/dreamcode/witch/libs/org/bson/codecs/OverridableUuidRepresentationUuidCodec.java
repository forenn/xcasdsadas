/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.UuidRepresentation;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.OverridableUuidRepresentationCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.UuidCodec;
import java.util.UUID;

public class OverridableUuidRepresentationUuidCodec
extends UuidCodec
implements OverridableUuidRepresentationCodec<UUID> {
    public OverridableUuidRepresentationUuidCodec() {
    }

    public OverridableUuidRepresentationUuidCodec(UuidRepresentation uuidRepresentation) {
        super(uuidRepresentation);
    }

    @Override
    public Codec<UUID> withUuidRepresentation(UuidRepresentation uuidRepresentation) {
        if (this.getUuidRepresentation().equals((Object)uuidRepresentation)) {
            return this;
        }
        return new OverridableUuidRepresentationUuidCodec(uuidRepresentation);
    }
}

