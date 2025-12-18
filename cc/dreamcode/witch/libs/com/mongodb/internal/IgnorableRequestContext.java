/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal;

import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import java.util.Map;
import java.util.stream.Stream;

public final class IgnorableRequestContext
implements RequestContext {
    public static final IgnorableRequestContext INSTANCE = new IgnorableRequestContext();

    private IgnorableRequestContext() {
    }

    @Override
    public <T> T get(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean hasKey(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void put(Object key, Object value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void delete(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        throw new UnsupportedOperationException();
    }
}

