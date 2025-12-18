/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.configuration;

import cc.dreamcode.witch.libs.org.bson.UuidRepresentation;
import cc.dreamcode.witch.libs.org.bson.assertions.Assertions;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.OverridableUuidRepresentationCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

final class OverridableUuidRepresentationCodecProvider
implements CodecProvider {
    private final CodecProvider wrapped;
    private final UuidRepresentation uuidRepresentation;

    OverridableUuidRepresentationCodecProvider(CodecProvider wrapped, UuidRepresentation uuidRepresentation) {
        this.uuidRepresentation = Assertions.notNull("uuidRepresentation", uuidRepresentation);
        this.wrapped = Assertions.notNull("wrapped", wrapped);
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.get(clazz, Collections.emptyList(), registry);
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, List<Type> typeArguments, CodecRegistry registry) {
        Codec<T> codec = this.wrapped.get(clazz, typeArguments, registry);
        if (codec instanceof OverridableUuidRepresentationCodec) {
            Codec codecWithUuidRepresentation = ((OverridableUuidRepresentationCodec)((Object)codec)).withUuidRepresentation(this.uuidRepresentation);
            codec = codecWithUuidRepresentation;
        }
        return codec;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        OverridableUuidRepresentationCodecProvider that = (OverridableUuidRepresentationCodecProvider)o;
        if (!this.wrapped.equals(that.wrapped)) {
            return false;
        }
        return this.uuidRepresentation == that.uuidRepresentation;
    }

    public int hashCode() {
        int result = this.wrapped.hashCode();
        result = 31 * result + this.uuidRepresentation.hashCode();
        return result;
    }

    public String toString() {
        return "OverridableUuidRepresentationCodecRegistry{wrapped=" + this.wrapped + ", uuidRepresentation=" + (Object)((Object)this.uuidRepresentation) + '}';
    }
}

