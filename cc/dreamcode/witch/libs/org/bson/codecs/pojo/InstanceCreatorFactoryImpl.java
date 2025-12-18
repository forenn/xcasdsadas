/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.codecs.pojo;

import cc.dreamcode.witch.libs.org.bson.codecs.pojo.CreatorExecutable;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.InstanceCreator;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.InstanceCreatorFactory;
import cc.dreamcode.witch.libs.org.bson.codecs.pojo.InstanceCreatorImpl;

final class InstanceCreatorFactoryImpl<T>
implements InstanceCreatorFactory<T> {
    private final CreatorExecutable<T> creatorExecutable;

    InstanceCreatorFactoryImpl(CreatorExecutable<T> creatorExecutable) {
        this.creatorExecutable = creatorExecutable;
    }

    @Override
    public InstanceCreator<T> create() {
        return new InstanceCreatorImpl<T>(this.creatorExecutable);
    }
}

