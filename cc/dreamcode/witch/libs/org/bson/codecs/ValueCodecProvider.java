/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs;

import cc.dreamcode.witch.libs.org.bson.codecs.AtomicBooleanCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.AtomicIntegerCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.AtomicLongCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BigDecimalCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BinaryCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.BooleanCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.ByteArrayCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.ByteCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.CharacterCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.CodeCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DateCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.Decimal128Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.DoubleCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.FloatCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.IntegerCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.LongCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.MaxKeyCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.MinKeyCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.ObjectIdCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.OverridableUuidRepresentationUuidCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.PatternCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.ShortCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.StringCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.SymbolCodec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import java.util.HashMap;
import java.util.Map;

public class ValueCodecProvider
implements CodecProvider {
    private final Map<Class<?>, Codec<?>> codecs = new HashMap();

    public ValueCodecProvider() {
        this.addCodecs();
    }

    @Override
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        return this.codecs.get(clazz);
    }

    private void addCodecs() {
        this.addCodec(new BinaryCodec());
        this.addCodec(new BooleanCodec());
        this.addCodec(new DateCodec());
        this.addCodec(new DoubleCodec());
        this.addCodec(new IntegerCodec());
        this.addCodec(new LongCodec());
        this.addCodec(new MinKeyCodec());
        this.addCodec(new MaxKeyCodec());
        this.addCodec(new CodeCodec());
        this.addCodec(new Decimal128Codec());
        this.addCodec(new BigDecimalCodec());
        this.addCodec(new ObjectIdCodec());
        this.addCodec(new CharacterCodec());
        this.addCodec(new StringCodec());
        this.addCodec(new SymbolCodec());
        this.addCodec(new OverridableUuidRepresentationUuidCodec());
        this.addCodec(new ByteCodec());
        this.addCodec(new PatternCodec());
        this.addCodec(new ShortCodec());
        this.addCodec(new ByteArrayCodec());
        this.addCodec(new FloatCodec());
        this.addCodec(new AtomicBooleanCodec());
        this.addCodec(new AtomicIntegerCodec());
        this.addCodec(new AtomicLongCodec());
    }

    private <T> void addCodec(Codec<T> codec) {
        this.codecs.put(codec.getEncoderClass(), codec);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o != null && this.getClass() == o.getClass();
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "ValueCodecProvider{}";
    }
}

