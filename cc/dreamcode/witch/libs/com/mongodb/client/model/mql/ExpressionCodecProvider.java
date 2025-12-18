/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.annotations.Beta;
import cc.dreamcode.witch.libs.com.mongodb.annotations.Immutable;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlExpression;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlExpressionCodec;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import cc.dreamcode.witch.libs.org.bson.codecs.Codec;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecProvider;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;

@Immutable
@Beta(value={Beta.Reason.CLIENT})
public final class ExpressionCodecProvider
implements CodecProvider {
    @Override
    @Nullable
    public <T> Codec<T> get(Class<T> clazz, CodecRegistry registry) {
        if (MqlExpression.class.equals(clazz)) {
            return new MqlExpressionCodec(registry);
        }
        return null;
    }
}

